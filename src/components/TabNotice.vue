
<template>
<section id="tab-notice" class="max-w-6xl mx-auto px-4 py-8 space-y-6 fade-in-up">
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <!-- 공지사항 및 FAQ -->
                <div class="bg-white p-6 rounded-3xl border border-slate-200 shadow-sm space-y-4">
                    <div class="flex justify-between items-center border-b pb-2">
                        <h2 class="text-lg font-bold text-slate-900">알림 센터 & FAQ</h2>
                        <button v-if="!isWritingNotice && currentUser && currentUser.userType === 'ADMIN'" @click="isWritingNotice = true" class="bg-amber-500 hover:bg-amber-600 text-white font-bold px-3 py-1.5 rounded-lg text-xs transition">공지 작성</button>
                    </div>

                    <div v-if="isWritingNotice" class="space-y-3 mt-4 border border-amber-500 p-4 rounded-xl bg-amber-50">
                        <h3 class="font-bold text-amber-600 text-sm mb-2">새 공지사항 등록 (관리자)</h3>
                        <input type="text" v-model="newNotice.title" placeholder="공지 제목" class="w-full px-3 py-2 border rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-amber-500">
                        <textarea v-model="newNotice.content" placeholder="공지 내용..." rows="4" class="w-full px-3 py-2 border rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-amber-500 resize-none"></textarea>
                        <div class="flex justify-end gap-2 mt-2">
                            <button @click="isWritingNotice = false" class="px-4 py-2 rounded-lg text-xs font-bold text-slate-500 hover:bg-slate-200 transition">취소</button>
                            <button @click="submitNotice" class="px-4 py-2 rounded-lg text-xs font-bold bg-slate-900 text-white hover:bg-slate-800 transition shadow">등록하기</button>
                        </div>
                    </div>

                    <div v-else class="space-y-4">
                        <div class="space-y-2 text-xs">
                            <h3 class="font-bold text-slate-800"><i class="fa-solid fa-bullhorn text-amber-500 mr-1"></i> 쇼핑몰 공지사항</h3>
                            <div v-if="notices.length === 0" class="p-3 text-slate-500">등록된 공지사항이 없습니다.</div>
                            <div v-for="notice in notices" :key="notice.id" class="p-3 border rounded-xl hover:bg-slate-50 transition flex flex-col gap-1 relative">
                                <button v-if="currentUser && currentUser.userType === 'ADMIN'" @click="deletePost(notice.id)" class="absolute top-2 right-2 text-red-500 hover:text-red-700 text-[11px] font-bold underline">삭제</button>
                                <div class="flex items-center gap-2 pr-8">
                                    <span class="text-[10px] bg-red-100 text-red-700 font-bold px-1.5 py-0.5 rounded">중요</span>
                                    <span class="font-bold text-slate-800 text-sm">{{ notice.title }}</span>
                                </div>
                                <p class="text-slate-600 mt-1">{{ notice.content }}</p>
                                <p class="text-[11px] text-slate-400 text-right">{{ new Date(notice.createdAt).toLocaleDateString() }}</p>
                            </div>
                        </div>
                        <div class="space-y-2 text-xs mt-6">
                            <h3 class="font-bold text-slate-800"><i class="fa-solid fa-circle-question text-blue-500 mr-1"></i> 자주 묻는 질문</h3>
                            <details class="p-3 border rounded-xl bg-slate-50 cursor-pointer">
                                <summary class="font-bold">영수증 주차 할인은 어떻게 받나요?</summary>
                                <p class="mt-2 text-slate-600">결제 시 점원에게 차량번호를 말씀해주시거나, 매장 내 할인 셀프등록기를 이용하시면 됩니다.</p>
                            </details>
                        </div>
                    </div>
                </div>

                <!-- 자유 게시판 -->
                <div class="bg-white p-6 rounded-3xl border border-slate-200 shadow-sm space-y-4">
                    <div class="flex justify-between items-center border-b pb-2">
                        <div>
                            <h2 class="text-lg font-bold text-slate-900">자유게시판</h2>
                            <p class="text-xs text-slate-500">쇼핑몰 이용객과 입점 상인의 소통 공간</p>
                        </div>
                        <button v-if="!isWriting && currentUser" @click="isWriting = true" class="bg-brand-main hover:bg-emerald-600 text-white font-bold px-3 py-1.5 rounded-lg text-xs transition">글쓰기</button>
                    </div>
                    
                    <div v-if="!currentUser" id="board-login-guard" class="bg-slate-50 p-8 rounded-2xl text-center text-xs text-slate-500 border border-dashed mt-4">
                        <i class="fa-solid fa-lock text-2xl text-slate-400 mb-2"></i>
                        <p>자유게시판은 **로그인한 회원(상인/고객)**만 이용 가능합니다.</p>
                        <button @click="$emit('openModal', 'modal-login')" class="mt-3 bg-slate-900 text-white font-bold px-4 py-2 rounded-xl text-xs hover:bg-slate-800 transition">로그인 하기</button>
                    </div>
                    
                    <div v-else-if="isWriting" class="space-y-3 mt-4 border border-brand-main p-4 rounded-xl bg-emerald-50">
                        <h3 class="font-bold text-brand-main text-sm mb-2">새 글 작성하기</h3>
                        <input type="text" v-model="newPost.title" placeholder="글 제목을 입력하세요" class="w-full px-3 py-2 border rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-brand-main">
                        <textarea v-model="newPost.content" placeholder="내용을 입력하세요..." rows="4" class="w-full px-3 py-2 border rounded-lg text-sm focus:outline-none focus:ring-2 focus:ring-brand-main resize-none"></textarea>
                        <div class="flex justify-end gap-2 mt-2">
                            <button @click="isWriting = false" class="px-4 py-2 rounded-lg text-xs font-bold text-slate-500 hover:bg-slate-200 transition">취소</button>
                            <button @click="submitPost" class="px-4 py-2 rounded-lg text-xs font-bold bg-slate-900 text-white hover:bg-slate-800 transition shadow">등록하기</button>
                        </div>
                    </div>
                    
                    <div v-else class="space-y-3 mt-4">
                        <div v-if="boards.length === 0" class="p-4 text-center text-slate-500 text-sm">등록된 글이 없습니다.</div>
                        <div v-for="post in boards" :key="post.id" 
                             :class="(post.author === 'admin' || post.author === '관리자') ? 'bg-amber-50 border-amber-300 shadow-sm' : 'bg-white border-slate-200 hover:border-brand-main'"
                             class="p-4 border rounded-xl transition cursor-pointer relative">
                            
                            <!-- 관리자 뱃지 -->
                            <div v-if="post.author === 'admin' || post.author === '관리자'" class="absolute top-0 right-0 transform translate-x-1 -translate-y-1">
                                <span class="bg-amber-400 text-white text-[9px] font-black px-1.5 py-0.5 rounded shadow"><i class="fa-solid fa-crown mr-0.5"></i>관리자</span>
                            </div>
                            <h4 class="font-bold text-slate-800">{{ post.title }}</h4>
                            <p class="text-xs text-slate-600 mt-1 line-clamp-2">{{ post.content }}</p>
                            <div class="flex justify-between items-center mt-3 text-[10px] text-slate-400">
                                <div>
                                    <span class="font-bold text-slate-500"><i class="fa-solid fa-user mr-1"></i>{{ post.author }}</span>
                                    <span class="ml-2">{{ new Date(post.createdAt).toLocaleString() }}</span>
                                </div>
                                <button v-if="currentUser && (currentUser.name === post.author || currentUser.userType === 'ADMIN')" @click="deletePost(post.id)" class="text-red-500 hover:text-red-700 underline font-bold px-2">삭제</button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'

const props = defineProps({
    currentUser: Object
})
defineEmits(['changeTab', 'openModal', 'closeModal'])

const notices = ref([])
const boards = ref([])


const isWriting = ref(false)
const newPost = ref({ title: '', content: '' })

const isWritingNotice = ref(false)
const newNotice = ref({ title: '', content: '' })

const submitNotice = async () => {
    if (!newNotice.value.title.trim() || !newNotice.value.content.trim()) {
        alert('제목과 내용을 모두 입력해주세요.');
        return;
    }
    try {
        const payload = {
            type: 'NOTICE',
            title: newNotice.value.title,
            content: newNotice.value.content,
            author: props.currentUser.name
        }
        const res = await fetch('http://localhost:8080/api/notices/write', {
            method: 'POST',
            headers: { 
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
            },
            body: JSON.stringify(payload)
        })
        if (res.ok) {
            alert('공지사항이 등록되었습니다!');
            newNotice.value.title = '';
            newNotice.value.content = '';
            isWritingNotice.value = false;
            loadData(); // 목록 새로고침
        } else {
            alert('공지 등록 실패');
        }
    } catch (e) {
        alert('서버 오류 발생');
    }
}

const submitPost = async () => {
    if (!newPost.value.title.trim() || !newPost.value.content.trim()) {
        alert('제목과 내용을 모두 입력해주세요.');
        return;
    }
    try {
        const payload = {
            type: 'BOARD',
            title: newPost.value.title,
            content: newPost.value.content,
            author: props.currentUser.name
        }
        const res = await fetch('http://localhost:8080/api/notices/write', {
            method: 'POST',
            headers: { 
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
            },
            body: JSON.stringify(payload)
        })
        if (res.ok) {
            alert('글이 등록되었습니다!');
            newPost.value.title = '';
            newPost.value.content = '';
            isWriting.value = false;
            loadData(); // 목록 새로고침
        } else {
            alert('글쓰기 실패');
        }
    } catch (e) {
        alert('서버 오류 발생');
    }
}

const deletePost = async (id) => {
    if (!confirm('정말로 이 글을 삭제하시겠습니까?')) return;
    try {
        const res = await fetch(`http://localhost:8080/api/notices/${id}`, {
            method: 'DELETE',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
            }
        });
        if (res.ok) {
            alert('삭제되었습니다.');
            loadData();
        } else {
            alert('삭제 실패');
        }
    } catch (e) {
        alert('서버 오류 발생');
    }
}

const loadData = async () => {
    try {
        const resNotice = await fetch('http://localhost:8080/api/notices/list?type=NOTICE')
        if (resNotice.ok) notices.value = await resNotice.json()

        const resBoard = await fetch('http://localhost:8080/api/notices/list?type=BOARD')
        if (resBoard.ok) boards.value = await resBoard.json()
    } catch(e) {
        console.error("데이터를 불러오지 못했습니다.", e)
    }
}

onMounted(() => {
    loadData()
})

// 로그인 상태가 변경될 때마다 데이터를 다시 불러올 수 있음 (선택적)
watch(() => props.currentUser, () => {
    if (props.currentUser) {
        loadData()
    }
})
</script>
