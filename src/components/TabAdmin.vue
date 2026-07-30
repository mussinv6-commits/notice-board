<template>
<section id="tab-admin" class="max-w-6xl mx-auto px-4 py-8 fade-in-up">
    <div class="bg-white p-8 rounded-3xl border border-slate-200 shadow-sm">
        <h2 class="text-2xl font-black text-slate-900 mb-2">관리자 대시보드</h2>
        <p class="text-sm text-slate-500 mb-6">주차 정기권 신청 목록 및 승인 처리</p>

        <!-- 일일 주차 현황 차트 (원형 그래프) -->
        <div class="mb-8 bg-slate-50 rounded-2xl p-6 border border-slate-200">
            <h3 class="font-bold text-slate-800 mb-4 flex items-center gap-2"><i class="fa-solid fa-chart-pie text-brand-main"></i> 실시간 주차 현황 차트</h3>
            <div class="flex flex-col md:flex-row items-center gap-8">
                <!-- 도넛 차트 CSS 그리기 -->
                <div class="relative w-48 h-48 rounded-full shadow-inner flex items-center justify-center shrink-0" 
                     style="background: conic-gradient(#3b82f6 0% 55%, #10b981 55% 75%, #f59e0b 75% 82%, #e2e8f0 82% 100%);">
                    <!-- 가운데 뚫린 구멍 (도넛 효과) -->
                    <div class="absolute w-32 h-32 bg-slate-50 rounded-full flex flex-col items-center justify-center shadow-sm">
                        <span class="text-xs text-slate-500 font-bold">총 주차면</span>
                        <span class="text-2xl font-black text-slate-800">1,200</span>
                    </div>
                </div>

                <!-- 범례(Legend) 및 통계 -->
                <div class="flex-grow w-full grid grid-cols-2 gap-4">
                    <div class="bg-white p-4 rounded-xl border border-slate-100 shadow-sm flex items-center justify-between">
                        <div class="flex items-center gap-2">
                            <span class="w-3 h-3 rounded-full bg-blue-500"></span>
                            <span class="text-xs font-bold text-slate-600">일반 차량</span>
                        </div>
                        <span class="font-black text-slate-800">660대</span>
                    </div>
                    <div class="bg-white p-4 rounded-xl border border-slate-100 shadow-sm flex items-center justify-between">
                        <div class="flex items-center gap-2">
                            <span class="w-3 h-3 rounded-full bg-emerald-500"></span>
                            <span class="text-xs font-bold text-slate-600">정기권 차량</span>
                        </div>
                        <span class="font-black text-slate-800">240대</span>
                    </div>
                    <div class="bg-white p-4 rounded-xl border border-slate-100 shadow-sm flex items-center justify-between">
                        <div class="flex items-center gap-2">
                            <span class="w-3 h-3 rounded-full bg-amber-500"></span>
                            <span class="text-xs font-bold text-slate-600">장애인/경차</span>
                        </div>
                        <span class="font-black text-slate-800">84대</span>
                    </div>
                    <div class="bg-white p-4 rounded-xl border border-slate-100 shadow-sm flex items-center justify-between">
                        <div class="flex items-center gap-2">
                            <span class="w-3 h-3 rounded-full bg-slate-200"></span>
                            <span class="text-xs font-bold text-slate-500">잔여 빈 자리</span>
                        </div>
                        <span class="font-black text-emerald-600">216대</span>
                    </div>
                </div>
            </div>
        </div>

        <!-- 상단 배너/공지사항 관리 -->
        <div class="mb-8 bg-white rounded-2xl p-6 border border-slate-200 shadow-sm">
            <h3 class="font-bold text-slate-800 mb-4 flex items-center gap-2"><i class="fa-solid fa-bullhorn text-brand-main"></i> 전체 공지사항 (상단 배너) 등록</h3>
            <div class="flex flex-col md:flex-row gap-4">
                <input type="text" v-model="newNoticeText" placeholder="예: [공지] 내일 주차장 바닥 공사로 지하 2층 주차 불가" class="flex-grow px-4 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main text-sm">
                <button @click="submitNotice" class="bg-slate-900 hover:bg-slate-800 text-white font-bold px-6 py-2 rounded-xl text-sm transition shadow-sm whitespace-nowrap">
                    배너 공지 등록
                </button>
            </div>
        </div>

        <!-- 기존 테이블 영역 제목 -->
        <h3 class="font-bold text-slate-800 mb-3 flex items-center gap-2"><i class="fa-solid fa-list text-brand-main"></i> 정기권 신청 목록 (대기/승인)</h3>
        
        <div class="bg-slate-50 border border-slate-200 rounded-2xl overflow-hidden">
            <table class="w-full text-left text-sm text-slate-600">
                <thead class="bg-slate-100 text-slate-700 font-bold border-b border-slate-200">
                    <tr>
                        <th class="px-6 py-4">신청자 (ID)</th>
                        <th class="px-6 py-4">차량 번호</th>
                        <th class="px-6 py-4">정기권 종류</th>
                        <th class="px-6 py-4">신청일 / 만료일</th>
                        <th class="px-6 py-4">상태</th>
                        <th class="px-6 py-4">관리</th>
                    </tr>
                </thead>
                <tbody>
                    <tr v-if="passes.length === 0">
                        <td colspan="6" class="px-6 py-10 text-center text-slate-500">현재 접수된 정기권 신청 내역이 없습니다.</td>
                    </tr>
                    <tr v-for="pass in passes" :key="pass.id" class="border-b border-slate-100 hover:bg-white transition">
                        <td class="px-6 py-4 font-bold text-slate-800">{{ pass.user.name }} ({{ pass.user.phone }})</td>
                        <td class="px-6 py-4">{{ pass.plate }}</td>
                        <td class="px-6 py-4">
                            <span class="bg-emerald-50 text-emerald-700 px-2 py-1 rounded font-bold text-xs">{{ pass.passType }}</span>
                        </td>
                        <td class="px-6 py-4 text-xs">{{ pass.startDate }} ~ {{ pass.endDate }}</td>
                        <td class="px-6 py-4 font-bold" :class="pass.status === '승인 완료' ? 'text-blue-600' : 'text-amber-500'">{{ pass.status }}</td>
                        <td class="px-6 py-4">
                            <button v-if="pass.status !== '승인 완료'" @click="approvePass(pass.id)" class="bg-slate-900 hover:bg-slate-800 text-white px-4 py-2 rounded-lg text-xs font-bold transition shadow-sm">
                                승인하기
                            </button>
                            <span v-else class="text-slate-400 text-xs font-bold"><i class="fa-solid fa-check"></i> 처리됨</span>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
</section>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const props = defineProps({
    currentUser: Object
})

const passes = ref([])


const newNoticeText = ref('')

const submitNotice = async () => {
    if (!newNoticeText.value.trim()) {
        alert('공지 내용을 입력해주세요.');
        return;
    }
    try {
        const payload = {
            type: 'NOTICE',
            title: newNoticeText.value,
            content: newNoticeText.value,
            author: props.currentUser.name
        }
        const res = await fetch('http://localhost:8080/api/notices/write', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        })
        if (res.ok) {
            alert('전체 공지가 등록되었습니다! 새로고침 시 상단 배너에 반영됩니다.');
            newNoticeText.value = '';
            // 전역 이벤트나 상태 관리로 알릴 수도 있지만 가장 심플하게 새로고침 유도
            window.location.reload(); 
        } else {
            alert('공지 등록 실패');
        }
    } catch(e) {
        alert('서버 오류 발생');
    }
}

const loadAllPasses = async () => {
    try {
        const res = await fetch('http://localhost:8080/api/passes/all')
        if (res.ok) {
            passes.value = await res.json()
        }
    } catch(e) {
        console.error("정기권 목록을 불러오지 못했습니다.", e)
    }
}

const approvePass = async (id) => {
    if (!confirm('해당 정기권을 승인 처리하시겠습니까?')) return;
    
    try {
        const res = await fetch(`http://localhost:8080/api/passes/${id}/approve`, {
            method: 'PUT'
        })
        if (res.ok) {
            alert('승인 처리되었습니다.');
            loadAllPasses(); // 리스트 새로고침
        } else {
            alert('처리에 실패했습니다.');
        }
    } catch(e) {
        alert('서버 오류');
    }
}

// 컴포넌트가 마운트될 때 데이터 로딩
onMounted(() => {
    loadAllPasses()
})
</script>
