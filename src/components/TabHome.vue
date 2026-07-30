<template>
<section id="tab-home" class="fade-in-up block">
            <!-- 히어로 배너 -->
            <div class="hero-banner w-full h-[360px] flex items-center justify-center text-center rounded-2xl overflow-hidden shadow-lg" style="background-image: linear-gradient(rgba(0, 0, 0, 0.4), rgba(0, 0, 0, 0.6)), url('/hero-bg.jpg'); background-size: cover; background-position: center;">
                <div class="text-white space-y-3 px-4">
                    <span class="bg-brand-main text-xs font-bold px-3 py-1 rounded-full mb-2 inline-block shadow">그랜드 오픈 이벤트</span>
                    <h2 class="text-4xl md:text-5xl font-black drop-shadow-md">멤버십 가입 시 10% 할인</h2>
                    <p class="text-lg opacity-90 drop-shadow-sm">쇼핑과 주차를 한 번에, 부평역사 쇼핑몰</p>
                </div>
            </div>

            <div class="max-w-6xl mx-auto px-4 -mt-12 relative z-10">
                <!-- 퀵 메뉴 -->
                <div class="bg-white rounded-2xl shadow-lg border border-slate-100 p-6 grid grid-cols-2 md:grid-cols-4 gap-4 text-center mb-8">
                    <button @click="$emit('changeTab', 'floor-guide')" class="group p-4 rounded-xl hover:bg-slate-50 transition border border-transparent hover:border-slate-200">
                        <i class="fa-solid fa-store text-3xl text-emerald-600 mb-2 group-hover:scale-110 transition-transform"></i>
                        <h4 class="font-bold text-slate-800">쇼핑몰 층별 안내</h4>
                    </button>
                    <button @click="$emit('changeTab', 'info')" class="group p-4 rounded-xl hover:bg-slate-50 transition border border-transparent hover:border-slate-200">
                        <i class="fa-solid fa-clock-rotate-left text-3xl text-blue-600 mb-2 group-hover:scale-110 transition-transform"></i>
                        <h4 class="font-bold text-slate-800">이용 요금표</h4>
                    </button>
                    <button @click="$emit('changeTab', 'dashboard')" class="group p-4 rounded-xl hover:bg-slate-50 transition border border-transparent hover:border-slate-200">
                        <i class="fa-solid fa-car text-3xl text-slate-600 mb-2 group-hover:scale-110 transition-transform"></i>
                        <h4 class="font-bold text-slate-800">내 차량 찾기</h4>
                    </button>
                    <button @click="$emit('openModal', 'modal-discount')" class="group p-4 rounded-xl hover:bg-amber-50 transition border border-transparent hover:border-amber-200">
                        <i class="fa-solid fa-tags text-3xl text-amber-500 mb-2 group-hover:scale-110 transition-transform"></i>
                        <h4 class="font-bold text-amber-800">고객 할인 등록</h4>
                    </button>
                </div>

                <div class="grid grid-cols-1 lg:grid-cols-4 gap-6">
                    <!-- 좌측 사이드 (마스코트 & 캘린더) -->
                    <aside class="lg:col-span-1 space-y-6">
                        <div class="surface-card bg-gradient-to-br from-brand-main to-brand-navy text-white p-5 rounded-3xl shadow-lg shadow-brand-main/20 relative overflow-hidden">
                            <div class="absolute w-32 h-32 bg-white/20 rounded-full -top-12 -right-12 blur-2xl"></div>
                            
                            <div class="relative flex flex-col items-center gap-2 mb-4 text-center">
                                <img src="/mascot.png" alt="솔솔방울" class="w-20 h-20 object-contain drop-shadow-lg animate-bounce-slow" />
                                <div>
                                    <h3 class="font-extrabold text-[15px]" style="color: #c7d2fe;">솔솔방울</h3>
                                    <p class="text-[12px] font-medium mt-1" style="color: #ffffff;">"오늘도 편안한 주차 되세요!"</p>
                                </div>
                            </div>
                            
                            <div class="p-3 rounded-xl text-xs leading-relaxed border shadow-sm" style="background-color: rgba(255, 255, 255, 0.9); color: #1e293b; border-color: rgba(255, 255, 255, 1); backdrop-filter: blur(8px);">
                                💡 <b style="color: #0f172a;">상인 회원 팁:</b> [할인 등록] 버튼으로 고객 주차를 즉시 감면해 줄 수 있습니다.
                            </div>
                        </div>

                        <div class="surface-card bg-white p-5 rounded-2xl shadow-sm">
                            <div class="flex items-center justify-between mb-4">
                                <h3 class="font-bold text-slate-900 text-sm flex items-center gap-2">
                                    <i class="fa-solid fa-calendar-days text-brand-main"></i> 정기권 캘린더
                                </h3>
                                <span class="text-xs font-semibold text-slate-500" id="calendar-month-year">2026.07</span>
                            </div>
                            <div class="grid grid-cols-7 gap-1 text-center text-xs mb-2 font-bold text-slate-400">
                                <span class="text-red-500">일</span><span>월</span><span>화</span><span>수</span><span>목</span><span>금</span><span class="text-blue-500">토</span>
                            </div>
                            <div class="grid grid-cols-7 gap-1 text-center text-xs font-medium" id="calendar-days-grid"></div>
                            <div class="mt-4 pt-3 border-t border-slate-100 text-[11px] space-y-1.5 text-slate-600">
                                <div class="flex items-center justify-between">
                                    <span class="flex items-center gap-1"><span class="w-2 h-2 rounded-full bg-brand-main"></span> 정기권 신청기간</span>
                                    <span class="font-bold text-slate-800">매월 20일~25일</span>
                                </div>
                            </div>
                        </div>
                    </aside>

                    <!-- 우측 메인 (이트로 먹거리 소개) -->
                    <div class="lg:col-span-3">
                        <div class="bg-white p-6 sm:p-8 rounded-2xl border border-slate-200 shadow-sm relative overflow-hidden h-full">
                            <div class="text-center mb-8 relative z-10">
                                <h2 class="text-2xl font-black text-slate-900 tracking-tight">부평역사 식당가 <span class="text-amber-600">이트로(EAT-RO)</span></h2>
                                <p class="text-sm text-slate-500 mt-2">다양한 맛집이 모여있는 프리미엄 다이닝 공간입니다.</p>
                            </div>
                            
                            <div class="grid grid-cols-2 md:grid-cols-4 gap-6 relative z-10">
                                <div class="group cursor-pointer text-center">
                                    <div class="w-24 h-24 sm:w-32 sm:h-32 mx-auto rounded-full overflow-hidden shadow-md mb-3 border-4 border-slate-50 group-hover:border-amber-400 transition-colors">
                                        <img src="https://images.unsplash.com/photo-1590301157890-4810ed352733?auto=format&fit=crop&w=300&q=80" alt="비빔밥" class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500">
                                    </div>
                                    <h4 class="font-bold text-slate-800 text-sm">전주비빔밥</h4>
                                </div>
                                <div class="group cursor-pointer text-center">
                                    <div class="w-24 h-24 sm:w-32 sm:h-32 mx-auto rounded-full overflow-hidden shadow-md mb-3 border-4 border-slate-50 group-hover:border-amber-400 transition-colors">
                                        <img src="https://images.unsplash.com/photo-1552611052-33e04de081de?auto=format&fit=crop&w=300&q=80" alt="삼계탕" class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500">
                                    </div>
                                    <h4 class="font-bold text-slate-800 text-sm">보양 삼계탕</h4>
                                </div>
                                <div class="group cursor-pointer text-center">
                                    <div class="w-24 h-24 sm:w-32 sm:h-32 mx-auto rounded-full overflow-hidden shadow-md mb-3 border-4 border-slate-50 group-hover:border-amber-400 transition-colors">
                                        <img src="https://images.unsplash.com/photo-1585032226651-759b368d7246?auto=format&fit=crop&w=300&q=80" alt="짜장면" class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500">
                                    </div>
                                    <h4 class="font-bold text-slate-800 text-sm">정통 중화요리</h4>
                                </div>
                                <div class="group cursor-pointer text-center">
                                    <div class="w-24 h-24 sm:w-32 sm:h-32 mx-auto rounded-full overflow-hidden shadow-md mb-3 border-4 border-slate-50 group-hover:border-amber-400 transition-colors">
                                        <img src="https://images.unsplash.com/photo-1555939594-58d7cb561ad1?auto=format&fit=crop&w=300&q=80" alt="스테이크" class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500">
                                    </div>
                                    <h4 class="font-bold text-slate-800 text-sm">프리미엄 스테이크</h4>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>
</template>

<script setup>
defineEmits(['changeTab', 'openModal', 'closeModal'])

</script>
