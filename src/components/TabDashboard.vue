
<template>
<section id="tab-dashboard" class="max-w-6xl mx-auto px-4 py-8 space-y-6 fade-in-up">
            <div class="glass-panel rounded-[2rem] p-8 sm:p-10 border border-slate-200/60 shadow-xl shadow-slate-200/50 relative overflow-hidden bg-white/70">
                <div class="brand-blob w-72 h-72 bg-emerald-200/40 -top-20 -right-20 blur-3xl rounded-full absolute mix-blend-multiply"></div>
                <div class="brand-blob w-64 h-64 bg-blue-200/30 bottom-10 right-32 blur-3xl rounded-full absolute mix-blend-multiply"></div>
                <div class="relative max-w-xl z-10">
                    <span class="inline-block px-3 py-1 bg-emerald-50 text-emerald-600 font-bold rounded-full text-xs mb-4 border border-emerald-100 shadow-sm">
                        <i class="fa-solid fa-shield-halved mr-1"></i> 사각지대 0% 스마트 통합 관리
                    </span>
                    <h2 class="text-3xl sm:text-4xl font-black text-slate-900 tracking-tight leading-snug">
                        스마트 무정차 <br/>주차 관리 시스템
                    </h2>
                    <p class="mt-3 text-slate-500 font-medium text-sm sm:text-base">상인 및 일반 방문고객을 위한 실시간 빈자리 확인 및 차량 조회</p>

                    <form @submit.prevent="searchVehicleLocation" class="mt-8 flex flex-col gap-3 relative">
                        <div class="flex gap-2 p-1.5 bg-white/80 backdrop-blur-md rounded-2xl border border-white/50 shadow-sm">
                            <input type="text" v-model="searchQuery" required placeholder="차량번호 뒷 4자리 (예: 3456)" class="px-5 py-3.5 bg-transparent text-slate-700 font-medium text-sm w-full focus:outline-none z-10 font-number">
                            <button type="submit" class="btn-press bg-slate-900 hover:bg-slate-800 text-white font-bold px-7 py-3.5 rounded-xl text-sm shrink-0 shadow-md shadow-slate-900/20 transition flex items-center gap-2 z-10">
                                <i class="fa-solid fa-magnifying-glass-location"></i> 조회
                            </button>
                        </div>
                        
                        <!-- 검색 결과 영역 -->
                        <div v-if="hasSearched" class="mt-3 z-10">
                            <div v-if="searchResults.length === 0" class="p-4 bg-red-50 text-red-600 rounded-xl border border-red-100 font-bold text-sm">
                                검색된 차량이 없습니다. 다시 확인해주세요.
                            </div>
                            <div v-else class="space-y-2">
                                <div v-for="car in searchResults" :key="car.id" class="p-4 bg-emerald-50 border border-emerald-200 rounded-xl flex justify-between items-center">
                                    <div>
                                        <p class="text-xs text-emerald-700 font-bold mb-1">검색 결과</p>
                                        <p class="font-black text-slate-800 text-lg">{{ car.plate }}</p>
                                    </div>
                                    <div class="text-right">
                                        <p class="text-xs text-slate-500">주차 위치</p>
                                        <p class="font-bold text-emerald-700 text-lg">{{ car.floor }}층 <span class="bg-white px-2 py-0.5 rounded border">{{ car.zone }}</span></p>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </form>
                </div>
            </div>

            <!-- 요약 카드 -->
            <div class="grid grid-cols-2 md:grid-cols-4 gap-5">
                <div class="surface-card p-6 rounded-3xl flex items-start justify-between">
                    <div>
                        <p class="text-[13px] text-slate-500 font-bold mb-1">총 주차 면수</p>
                        <p class="text-3xl font-black text-slate-900 font-number">250 <span class="text-sm font-bold text-slate-400">면</span></p>
                    </div>
                    <div class="w-12 h-12 rounded-[1rem] bg-slate-100/80 text-slate-500 flex items-center justify-center shrink-0 shadow-inner"><i class="fa-solid fa-square-parking text-lg"></i></div>
                </div>
                <div class="surface-card p-6 rounded-3xl flex items-start justify-between">
                    <div>
                        <p class="text-[13px] text-emerald-600 font-bold mb-1">현재 주차 가능</p>
                        <p class="text-3xl font-black text-emerald-500 font-number" id="metric-vacant">{{ parkingStatus.vacant }} <span class="text-sm font-bold text-emerald-300">면</span></p>
                    </div>
                    <div class="w-12 h-12 rounded-[1rem] bg-emerald-50 text-emerald-500 flex items-center justify-center shrink-0 shadow-inner"><i class="fa-solid fa-circle-check text-lg"></i></div>
                </div>
                <div class="surface-card p-6 rounded-3xl flex items-start justify-between">
                    <div>
                        <p class="text-[13px] text-blue-600 font-bold mb-1">정기권 이용</p>
                        <p class="text-3xl font-black text-blue-500 font-number">112 <span class="text-sm font-bold text-blue-300">대</span></p>
                    </div>
                    <div class="w-12 h-12 rounded-[1rem] bg-blue-50 text-blue-500 flex items-center justify-center shrink-0 shadow-inner"><i class="fa-solid fa-id-card text-lg"></i></div>
                </div>
                <div class="surface-card p-6 rounded-3xl flex items-start justify-between">
                    <div>
                        <p class="text-[13px] text-purple-600 font-bold mb-1">전기차 배려석</p>
                        <p class="text-3xl font-black text-purple-500 font-number">14 <span class="text-sm font-bold text-purple-300">대</span></p>
                    </div>
                    <div class="w-12 h-12 rounded-[1rem] bg-purple-50 text-purple-500 flex items-center justify-center shrink-0 shadow-inner"><i class="fa-solid fa-charging-station text-lg"></i></div>
                </div>
            </div>

            <!-- 주차 층별 맵 -->
            <div class="bg-white p-6 rounded-3xl border border-slate-200 shadow-sm">
                <div class="flex flex-col sm:flex-row sm:items-center justify-between pb-4 border-b border-slate-100 gap-3">
                    <div>
                        <h2 class="text-base font-bold text-slate-900 flex items-center gap-2">
                            <i class="fa-solid fa-map text-brand-main"></i> 층별 실시간 현황 (샘플)
                        </h2>
                    </div>
                    <div class="flex bg-slate-100 p-1 rounded-xl text-xs font-bold">
                        <button class="px-3 py-1.5 rounded-lg bg-white text-brand-main shadow-sm transition">1F (지상/상인)</button>
                        <button class="px-3 py-1.5 rounded-lg text-slate-600 transition">B1F (일반)</button>
                        <button class="px-3 py-1.5 rounded-lg text-slate-600 transition">B2F (정기/전기)</button>
                    </div>
                </div>
                <div class="py-3 flex flex-wrap gap-4 text-xs font-medium text-slate-600 border-b border-slate-50">
                    <span class="flex items-center gap-1.5"><span class="w-3 h-3 rounded-full bg-emerald-500"></span> 가능</span>
                    <span class="flex items-center gap-1.5"><span class="w-3 h-3 rounded-full bg-red-500"></span> 만차</span>
                    <span class="flex items-center gap-1.5"><span class="w-3 h-3 rounded-full bg-amber-500"></span> 상인지정석</span>
                </div>
                <div class="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-6 gap-3 pt-4">
                    <div v-for="zone in ['A-10', 'A-11', 'A-12', 'B-07', 'B-08', 'C-05', 'D-21', 'D-22']" :key="zone" 
                         :class="getZoneClass(zone)" 
                         class="h-20 rounded-xl flex flex-col items-center justify-center font-bold transition">
                        <span>{{ zone }}</span>
                        <i v-if="isOccupied(zone)" class="fa-solid fa-car mt-1"></i>
                    </div>
                </div>
            </div>
        </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'

const searchQuery = ref('')
const searchResults = ref([])
const hasSearched = ref(false)
const parkingStatus = ref({ vacant: 250, parkedCars: [] })

const loadParkingStatus = async () => {
    try {
        const res = await fetch('http://localhost:8080/api/parking/status')
        if (res.ok) {
            parkingStatus.value = await res.json()
        }
    } catch(e) {}
}

onMounted(() => {
    loadParkingStatus()
})

const isOccupied = (zone) => {
    return parkingStatus.value.parkedCars.some(car => car.zone === zone)
}

const getZoneClass = (zone) => {
    if (isOccupied(zone)) {
        return 'bg-red-50 border border-red-200 text-slate-400 opacity-60'
    } else {
        return 'bg-emerald-50 border-2 border-emerald-200 text-emerald-700'
    }
}

const searchVehicleLocation = async () => {
    if (!searchQuery.value.trim()) {
        alert('차량 번호를 입력해주세요!');
        return;
    }
    
    try {
        const res = await fetch(`http://localhost:8080/api/parking/search?plate=${encodeURIComponent(searchQuery.value)}`)
        if (res.ok) {
            searchResults.value = await res.json()
            hasSearched.value = true
        } else {
            alert('조회에 실패했습니다.');
        }
    } catch(e) {
        alert('서버 오류 발생');
    }
}
</script>
