<template>
<section id="tab-floor-guide" class="max-w-4xl mx-auto px-4 py-8 space-y-6 fade-in-up">
            <div class="bg-white p-6 rounded-3xl border border-slate-200 shadow-sm space-y-6">
                <div class="text-center mb-6">
                    <h2 class="text-2xl font-black text-slate-900">부평역사 쇼핑몰 층별 안내</h2>
                    <p class="text-sm text-slate-500 mt-1">입점 매장 및 시설 위치를 확인하세요.</p>
                </div>
                <div class="flex border-b border-slate-200 text-sm font-bold bg-slate-50 overflow-x-auto rounded-t-xl">
                    <button class="flex-1 py-3 text-brand-main border-b-2 border-brand-main">3F (식당가/문화)</button>
                    <button class="flex-1 py-3 text-slate-500 hover:text-slate-800 transition">2F (패션/잡화)</button>
                    <button class="flex-1 py-3 text-slate-500 hover:text-slate-800 transition">1F (로비/화장품)</button>
                    <button class="flex-1 py-3 text-slate-500 hover:text-slate-800 transition">B1F (대형마트)</button>
                </div>
                <div class="pt-4 space-y-6">
                    <div class="w-full h-48 bg-slate-100 rounded-2xl border border-slate-200 flex flex-col items-center justify-center relative overflow-hidden">
                        <i class="fa-regular fa-map text-5xl text-slate-300 mb-2"></i>
                        <span class="text-xs text-slate-400 font-bold">3F Floor Plan MAP</span>
                    </div>
                    <table class="w-full text-left text-sm border-collapse">
                        <thead class="bg-slate-50 text-slate-600 font-bold">
                            <tr><th class="p-3 border-b">매장명</th><th class="p-3 border-b">영업시간</th><th class="p-3 border-b text-right">연락처</th></tr>
                        </thead>
                        <tbody class="divide-y divide-slate-100">
                            <tr class="hover:bg-slate-50"><td class="p-3 font-bold">아웃백스테이크하우스</td><td class="p-3">10:30 ~ 22:00</td><td class="p-3 text-right">032-123-4567</td></tr>
                            <tr class="hover:bg-slate-50"><td class="p-3 font-bold">푸드코트 이트로</td><td class="p-3">11:00 ~ 21:00</td><td class="p-3 text-right">032-123-4568</td></tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </section>
</template>

<script setup>
</script>
