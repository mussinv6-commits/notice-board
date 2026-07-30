
<template>
<section id="tab-pass" class="max-w-4xl mx-auto px-4 py-8 fade-in-up">
            <div class="bg-white p-8 rounded-3xl border border-slate-200 shadow-sm">
                <h2 class="text-2xl font-black text-slate-900 mb-2">정기권 신청 센터</h2>
                <p class="text-sm text-slate-500 mb-6">부평역사 쇼핑몰 상인 및 근로자, 정기 이용객을 위한 정기권 관리</p>

                <!-- 서브 탭 -->
                <div class="flex border-b border-slate-200 text-xs font-bold space-x-6 mb-6 overflow-x-auto">
                    <button @click="currentSubTab = 'apply'" :class="{'border-b-2 border-brand-main text-brand-main': currentSubTab === 'apply', 'text-slate-500': currentSubTab !== 'apply'}" class="pb-3 whitespace-nowrap">정기권 신청</button>
                    <button @click="currentSubTab = 'status'" :class="{'border-b-2 border-brand-main text-brand-main': currentSubTab === 'status', 'text-slate-500': currentSubTab !== 'status'}" class="pb-3 whitespace-nowrap">발매 현황</button>
                    <button @click="currentSubTab = 'myinfo'; loadMyPasses()" :class="{'border-b-2 border-brand-main text-brand-main': currentSubTab === 'myinfo', 'text-slate-500': currentSubTab !== 'myinfo'}" class="pb-3 whitespace-nowrap">나의 신청 정보</button>
                    <button @click="currentSubTab = 'refund'" :class="{'border-b-2 border-brand-main text-brand-main': currentSubTab === 'refund', 'text-slate-500': currentSubTab !== 'refund'}" class="pb-3 whitespace-nowrap">환불 신청</button>
                    <button @click="currentSubTab = 'guide'" :class="{'border-b-2 border-brand-main text-brand-main': currentSubTab === 'guide', 'text-slate-500': currentSubTab !== 'guide'}" class="pb-3 whitespace-nowrap">이용 안내</button>
                </div>

                <div v-show="currentSubTab === 'apply'" class="space-y-4 max-w-xl">
                    <div class="bg-amber-50 p-4 rounded-2xl border border-amber-200 text-xs text-amber-800">
                        <i class="fa-solid fa-circle-info mr-1"></i> 정기권은 매월 20일~25일에 익월 신청을 접수하며, 선착순 및 상인 우선 배정됩니다.
                    </div>
                    <form @submit.prevent="handlePassApplication" class="space-y-4">
                        <div>
                            <label class="block text-xs font-bold text-slate-700 mb-1">신청 기간 *</label>
                            <select v-model="passForm.passType" class="w-full px-3 py-2 border rounded-xl text-xs focus:ring-2 focus:ring-brand-main outline-none">
                                <option value="1개월">1개월</option>
                                <option value="3개월">3개월</option>
                                <option value="6개월">6개월</option>
                                <option value="1년">1년</option>
                            </select>
                        </div>
                        <div>
                            <label class="block text-xs font-bold text-slate-700 mb-1">차량 번호 *</label>
                            <input type="text" v-model="passForm.plate" required placeholder="예: 123가 4567" class="w-full px-3 py-2 border rounded-xl text-xs focus:ring-2 focus:ring-brand-main outline-none">
                        </div>
                        <button type="submit" class="btn-press w-full bg-slate-900 hover:bg-slate-800 text-white font-bold py-3 rounded-xl text-xs transition shadow mt-4">
                            정기권 신청하기 (API 호출)
                        </button>
                    </form>
                </div>

                <div v-show="currentSubTab === 'status'" class="space-y-4">
                    <div class="grid grid-cols-3 gap-4 text-center">
                        <div class="bg-slate-50 p-4 rounded-2xl border"><p class="text-xs text-slate-500">총 정기권 쿼터</p><p class="text-xl font-bold mt-1">150 대</p></div>
                        <div class="bg-slate-50 p-4 rounded-2xl border"><p class="text-xs text-slate-500">현재 배정 완료</p><p class="text-xl font-bold text-blue-600 mt-1">112 대</p></div>
                        <div class="bg-slate-50 p-4 rounded-2xl border"><p class="text-xs text-slate-500">잔여 신청 가능</p><p class="text-xl font-bold text-brand-main mt-1">38 대</p></div>
                    </div>
                </div>

                <div v-show="currentSubTab === 'myinfo'" class="space-y-4">
                    <div v-if="!currentUser" class="text-sm text-slate-500 font-bold text-red-500">로그인이 필요합니다.</div>
                    <div v-else-if="myPasses.length === 0" class="text-sm text-slate-500">신청한 정기권 내역이 없습니다.</div>
                    <div v-for="pass in myPasses" :key="pass.id" class="p-4 border rounded-2xl bg-slate-50 text-xs space-y-2">
                        <div class="flex justify-between font-bold text-slate-800">
                            <span class="text-lg">{{ pass.passType }} 정기권</span>
                            <span class="bg-brand-main text-white px-2 py-1 rounded-md">{{ pass.status }}</span>
                        </div>
                        <p class="text-slate-600 text-sm">신청 차량: <span class="font-bold text-slate-800">{{ pass.plate }}</span></p>
                        <p class="text-slate-600 text-sm">유효 기간: {{ pass.startDate }} ~ {{ pass.endDate }}</p>
                    </div>
                </div>

                <div v-show="currentSubTab === 'refund'" class="space-y-4 max-w-xl">
                    <p class="text-xs text-slate-600">중도 해지 및 잔여 일수에 대한 정기권 환불을 신청합니다.</p>
                    <input type="text" placeholder="환불 사유 입력" class="w-full px-3 py-2 border rounded-xl text-xs focus:outline-none focus:ring-2 focus:ring-red-500">
                    <button @click="alert('정기권 환불 신청이 접수되었습니다.')" class="bg-red-600 text-white font-bold px-4 py-2 rounded-xl text-xs">환불 신청 제출</button>
                </div>

                <div v-show="currentSubTab === 'guide'" class="space-y-3 text-xs leading-relaxed text-slate-600">
                    <p class="font-bold text-slate-800">■ 정기권 이용 수칙</p>
                    <p>1. 정기권은 등록된 1대 차량에만 적용되며 타인 양도가 금지됩니다.</p>
                    <p>2. 지정 구역 외 주차 시 차주에게 안내 경고 문자가 발송될 수 있습니다.</p>
                </div>
            </div>
        </section>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
    currentUser: Object
})

const currentSubTab = ref('apply')
const passForm = ref({ passType: '1개월', plate: '' })
const myPasses = ref([])

watch(() => props.currentUser, (newVal) => {
    if (newVal && newVal.plate) {
        passForm.value.plate = newVal.plate;
    }
}, { immediate: true })

const handlePassApplication = async () => {
    if (!props.currentUser) {
        alert('로그인 후 이용 가능합니다. 상단에서 로그인을 먼저 해주세요!');
        return;
    }
    try {
        const payload = {
            userId: String(props.currentUser.id),
            plate: passForm.value.plate,
            passType: passForm.value.passType
        }
        const res = await fetch('http://localhost:8080/api/passes/apply', {
            method: 'POST',
            headers: { 
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
            },
            body: JSON.stringify(payload)
        })
        if (res.ok) {
            alert('정기권 신청이 완료되었습니다!');
            passForm.value.plate = '';
            currentSubTab.value = 'myinfo';
            loadMyPasses();
        } else {
            alert('신청 실패: ' + await res.text());
        }
    } catch(e) {
        alert('서버 오류 발생');
    }
}

const loadMyPasses = async () => {
    if (!props.currentUser) return;
    try {
        const res = await fetch(`http://localhost:8080/api/passes/my?userId=${props.currentUser.id}`, {
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
            }
        })
        if (res.ok) {
            myPasses.value = await res.json()
        }
    } catch(e) {
        console.error(e)
    }
}
</script>
