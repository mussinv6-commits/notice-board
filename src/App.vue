<template>

    <!-- 최상단 유틸리티 바 -->
    <div class="bg-slate-50 border-b border-slate-200 text-[11px]">
        <div class="max-w-6xl mx-auto px-4 h-10 flex items-center justify-between">
            <div class="flex items-center space-x-3 text-slate-500 font-medium">
                <span class="text-brand-main"><i class="fa-solid fa-tree mr-1"></i>부평역사 쇼핑몰 통합관리 v3.1</span>
                <span class="hidden sm:inline">|</span>
                <span class="hidden sm:inline">실시간 관제 정상 작동 중</span>
            </div>
            <div class="flex items-center space-x-4">
                <div class="flex items-center space-x-1 border border-slate-300 rounded px-1 bg-white">
                    <i class="fa-solid fa-globe text-slate-400 text-[10px]"></i>
                    <select id="lang-select" onchange="changeLanguage(this.value)" class="bg-transparent text-slate-600 focus:outline-none cursor-pointer text-[11px]">
                        <option value="ko">한국어</option>
                        <option value="en">English</option>
                        <option value="cn">中文</option>
                        <option value="jp">日本語</option>
                    </select>
                </div>
                <div id="auth-buttons" class="space-x-3" v-if="!currentUser">
                    <button @click="openModal('modal-login')" class="text-slate-600 hover:text-brand-main font-bold"><i class="fa-solid fa-right-to-bracket mr-1"></i><span data-i18n="login">로그인</span></button>
                    <button @click="openModal('modal-signup')" class="text-slate-600 hover:text-brand-main font-bold"><i class="fa-solid fa-user-plus mr-1"></i><span data-i18n="signup">회원가입</span></button>
                </div>
                <div id="user-profile-badge" class="flex items-center space-x-2" v-else>
                    <span id="logged-user-info" class="font-bold text-brand-main">{{ currentUser.name }}님</span>
                    <button @click="currentTab = 'mypage'" class="text-xs text-slate-500 hover:text-slate-800 ml-1">마이페이지</button>
                    <button @click="logout()" class="text-xs text-slate-400 hover:text-red-500 underline ml-2">로그아웃</button>
                </div>
            </div>
        </div>
    </div>

    <!-- 메인 헤더 & GNB -->
    <header class="glass-nav sticky top-0 z-40 shadow-sm">
        <div class="max-w-6xl mx-auto px-4 h-20 flex items-center justify-between">
            <div class="flex items-center space-x-3 cursor-pointer" @click="currentTab = 'home'">
                <div class="w-11 h-11 rounded-2xl bg-gradient-to-br from-brand-main to-brand-light flex items-center justify-center text-white shadow-lg shadow-brand-main/30 relative">
                    <i class="fa-solid fa-cube text-xl"></i>
                    <span class="absolute -top-1 -right-1 flex h-3.5 w-3.5">
                        <span class="animate-ping absolute inline-flex h-full w-full rounded-full bg-brand-light opacity-75"></span>
                        <span class="relative inline-flex rounded-full h-3.5 w-3.5 bg-brand-main border-2 border-white"></span>
                    </span>
                </div>
                <div>
                    <h1 class="text-2xl font-black text-slate-800 tracking-tight leading-none">부평역사 <span class="text-brand-main">쇼핑몰</span></h1>
                    <p class="text-[11px] font-bold text-brand-light tracking-wider mt-0.5 uppercase">Integrated Management System</p>
                </div>
            </div>

            <nav class="hidden md:flex items-center space-x-6 lg:space-x-8 text-[15px] font-bold text-slate-500">
                <button @click="currentTab = 'home'" class="gnb-link transition hover:text-slate-900" :class="{ 'text-slate-900 active': currentTab === 'home' }">쇼핑몰 홈</button>
                <button @click="currentTab = 'dashboard'" class="gnb-link transition hover:text-slate-900" :class="{ 'text-slate-900 active': currentTab === 'dashboard' }">주차 관제</button>
                <button @click="currentTab = 'floor-guide'" class="gnb-link transition hover:text-slate-900" :class="{ 'text-slate-900 active': currentTab === 'floor-guide' }">층별 안내</button>
                <button @click="currentTab = 'pass'" class="gnb-link transition hover:text-slate-900" :class="{ 'text-slate-900 active': currentTab === 'pass' }">정기권 신청</button>
                <button @click="currentTab = 'notice'" class="gnb-link transition hover:text-slate-900" :class="{ 'text-slate-900 active': currentTab === 'notice' }">알림/게시판</button>
                
                <button v-if="currentUser && currentUser.auth === 1" @click="currentTab = 'admin'" class="ml-4 px-4 py-2 rounded-xl text-[13px] font-black bg-brand-navy text-white hover:bg-slate-800 transition shadow-md shadow-brand-navy/20 flex items-center btn-press">
                    <i class="fa-solid fa-user-shield mr-2 text-brand-light"></i>관리자 대시보드
                </button>
            </nav>
        </div>
    </header>

    <!-- 공지사항 배너 -->
    <div class="bg-brand-main text-emerald-50 py-2 px-4 text-xs">
        <div class="max-w-6xl mx-auto flex items-center justify-between">
            <div class="flex items-center space-x-2 truncate">
                <span id="announcement-badge" class="bg-emerald-800 text-white font-bold px-2 py-0.5 rounded text-[10px]">솔솔방울 알림</span>
                <span class="truncate font-medium">
                    {{ latestNotice }}
                </span>
            </div>
            <div class="text-[11px] text-emerald-300 shrink-0 hidden md:flex items-center gap-3">
                <span><i class="fa-solid fa-phone mr-1"></i>주차민원: 032-123-4567</span>
            </div>
        </div>
    </div>

    <!-- 메인 컨텐츠 영역 -->
    <main class="flex-grow pb-16 bg-slate-50">
        
        <!-- ========================================== -->
        <!-- TAB 1: 쇼핑몰 홈(이전 형태 통합)            -->
        <!-- ========================================== -->
        <TabHome v-show="currentTab === 'home'"  @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- TAB 2: 주차 관리센터(대시보드)               -->
        <!-- ========================================== -->
        <TabDashboard v-show="currentTab === 'dashboard'"  @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- TAB 3: 층별 안내                             -->
        <!-- ========================================== -->
        <TabFloorGuide v-show="currentTab === 'floor-guide'"  @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- TAB 4: 정기권 신청 (서브 탭 포함)              -->
        <!-- ========================================== -->
        <TabPass v-show="currentTab === 'pass'" :currentUser="currentUser" @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- TAB 5: 알림 및 자유게시판 통합                -->
        <!-- ========================================== -->
        <TabNotice v-show="currentTab === 'notice'" :currentUser="currentUser" @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- TAB ADMIN: 관리자 대시보드                   -->
        <!-- ========================================== -->
        <TabAdmin v-show="currentTab === 'admin'" :currentUser="currentUser" @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- TAB 6: 마이페이지                            -->
        <!-- ========================================== -->
        <TabMypage v-show="currentTab === 'mypage'" :currentUser="currentUser" @update-user="currentUser = $event" @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

        <!-- ========================================== -->
        <!-- 기타 서브 내용/할인 안내 (껍데기 유지)       -->
        <!-- ========================================== -->
        <TabInfo v-show="currentTab === 'info'"  @change-tab="currentTab = $event" @open-modal="openModal($event)" @close-modal="closeModal($event)" />

    </main>

    <!-- 푸터 -->
    <footer class="bg-slate-900 text-slate-400 py-10 mt-auto">
        <div class="max-w-6xl mx-auto px-4 text-sm">
            <div class="flex space-x-6 border-b border-slate-700 pb-6 mb-6 text-slate-300 font-bold">
                <a href="#" class="hover:text-white">회사소개</a>
                <a href="#" class="hover:text-white">이용약관</a>
                <a href="#" class="text-white">개인정보처리방침</a>
            </div>
            <p>인천광역시 부평구 부평역사 쇼핑몰 | 대표전화: 032-123-4567</p>
            <p class="mt-2 text-slate-500">COPYRIGHT © 2026 BUPYEONG STATION MALL. ALL RIGHTS RESERVED.</p>
        </div>
    </footer>

    <!-- MODAL 1: SIGN-UP (스프링부트 DB용) -->
    <div id="modal-signup" class="fixed inset-0 bg-slate-900/60 backdrop-blur-sm z-50 flex items-center justify-center p-4" v-show="activeModal === 'modal-signup'">
        <div class="modal-panel bg-white rounded-3xl max-w-md w-full p-6 shadow-2xl space-y-4 border relative">
            <button @click="closeModal('modal-signup')" class="absolute top-5 right-5 text-slate-400 hover:text-slate-800"><i class="fa-solid fa-xmark text-lg"></i></button>
            <div>
                <h3 class="text-lg font-bold text-slate-900">회원가입</h3>
                <p class="text-xs text-slate-500 mt-0.5">상인 및 일반 고객 회원가입</p>
            </div>
            <form @submit.prevent="handleSignup" class="space-y-3 text-xs">
                <div>
                    <label class="block font-bold text-slate-700 mb-1">회원 유형 선택 *</label>
                    <div class="grid grid-cols-2 gap-2">
                        <label class="border p-2.5 rounded-xl flex items-center gap-2 cursor-pointer hover:bg-slate-50">
                            <input type="radio" name="signup-usertype" value="상인 회원" v-model="signupForm.userType">
                            <span class="font-bold text-slate-800">상인 회원</span>
                        </label>
                        <label class="border p-2.5 rounded-xl flex items-center gap-2 cursor-pointer hover:bg-slate-50">
                            <input type="radio" name="signup-usertype" value="고객 회원" v-model="signupForm.userType">
                            <span class="font-bold text-slate-800">고객 회원</span>
                        </label>
                    </div>
                </div>
                <div><label class="block font-bold text-slate-700 mb-1">아이디 *</label><input type="text" required placeholder="아이디 입력" v-model="signupForm.userId" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main"></div>
                <div><label class="block font-bold text-slate-700 mb-1">비밀번호 *</label><input type="password" required placeholder="비밀번호 입력" v-model="signupForm.password" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main"></div>
                <div><label class="block font-bold text-slate-700 mb-1">이름 *</label><input type="text" id="su-name" required placeholder="홍길동" v-model="signupForm.name" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main"></div>
                <div><label class="block font-bold text-slate-700 mb-1">이메일 *</label><input type="email" required placeholder="example@email.com" v-model="signupForm.email" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main"></div>
                <div><label class="block font-bold text-slate-700 mb-1">차량번호 (선택)</label><input type="text" id="su-plate" placeholder="예: 123가 4567" v-model="signupForm.carNum" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main"></div>
                <button type="submit" class="btn-press w-full bg-brand-main hover:bg-emerald-800 text-white font-bold py-3 rounded-xl text-xs transition shadow mt-2">API 회원가입 완료</button>
            </form>
        </div>
    </div>

    <!-- MODAL 2: LOGIN -->
    <div id="modal-login" class="fixed inset-0 bg-slate-900/60 backdrop-blur-sm z-50 flex items-center justify-center p-4" v-show="activeModal === 'modal-login'">
        <div class="modal-panel bg-white rounded-3xl max-w-sm w-full p-6 shadow-2xl space-y-4 border relative">
            <button @click="closeModal('modal-login')" class="absolute top-5 right-5 text-slate-400 hover:text-slate-800"><i class="fa-solid fa-xmark text-lg"></i></button>
            <div class="text-center">
                <h3 class="text-lg font-black text-slate-900">로그인</h3>
                <p class="text-xs text-slate-500 mt-1">부평역사 쇼핑몰 통합 계정</p>
            </div>
            <form @submit.prevent="handleLogin" class="space-y-3 text-sm">
                <input type="text" id="login-id" required placeholder="아이디" v-model="loginForm.userId" class="w-full px-4 py-3 border rounded-xl outline-none focus:ring-2 focus:ring-brand-main">
                <input type="password" required placeholder="비밀번호" v-model="loginForm.password" class="w-full px-4 py-3 border rounded-xl outline-none focus:ring-2 focus:ring-brand-main">
                <select id="login-usertype" v-model="loginForm.userType" class="w-full px-4 py-3 border rounded-xl font-bold text-slate-800 bg-slate-50 outline-none">
                    <option value="ADMIN">관리자 (ADMIN)</option>
                    <option value="상인 회원" selected>상인 회원 (SHOP)</option>
                    <option value="고객 회원">고객 회원 (DRIVER)</option>
                </select>
                <button type="submit" class="btn-press w-full bg-slate-900 hover:bg-slate-800 text-white font-bold py-3 rounded-xl transition shadow mt-2">로그인</button>
            </form>
        </div>
    </div>

    <!-- MODAL 3: DISCOUNT -->
    <div id="modal-discount" class="fixed inset-0 bg-slate-900/60 backdrop-blur-sm z-50 flex items-center justify-center p-4" v-show="activeModal === 'modal-discount'">
        <div class="modal-panel bg-white rounded-3xl max-w-md w-full p-6 shadow-2xl space-y-4 border relative">
            <button @click="closeModal('modal-discount')" class="absolute top-5 right-5 text-slate-400 hover:text-slate-800"><i class="fa-solid fa-xmark text-lg"></i></button>
            <div>
                <h3 class="text-lg font-bold text-slate-900">영수증 주차 할인 등록</h3>
                <p class="text-xs text-slate-500 mt-1">이용 고객 주차요금 자동 감면 (상인 전용)</p>
            </div>
            <form @submit.prevent="handleDiscountSubmit" class="space-y-3 text-xs">
                <div>
                    <label class="block font-bold text-slate-700 mb-1">차량번호</label>
                    <input type="text" required v-model="discountForm.plate" placeholder="예: 123가 4567" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main">
                </div>
                <div>
                    <label class="block font-bold text-slate-700 mb-1">구매 금액 / 할인 선택</label>
                    <select v-model="discountForm.discountType" class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main">
                        <option value="1시간 무료">1만원 이상 (1시간 무료)</option>
                        <option value="2시간 무료">3만원 이상 (2시간 무료)</option>
                        <option value="3시간 무료">5만원 이상 (3시간 무료)</option>
                        <option value="종일 무료">10만원 이상 (종일 무료)</option>
                    </select>
                </div>
                <button type="submit" class="w-full bg-amber-500 hover:bg-amber-600 text-white font-bold py-3 rounded-xl text-xs shadow transition">할인 적용 처리</button>
            </form>
        </div>
    </div>

    <!-- 🌟 MODAL 4: ADMIN SERVER (관리자 관제 서버) 🌟 -->
    <div id="modal-admin-server" class="fixed inset-0 bg-slate-900/80 backdrop-blur-md z-50 hidden flex items-center justify-center p-4">
        <div class="modal-panel bg-white rounded-3xl max-w-4xl w-full max-h-[85vh] overflow-hidden shadow-2xl border flex flex-col">
            <div class="bg-slate-900 text-white p-4 flex justify-between items-center">
                <div class="flex items-center gap-2">
                    <span class="w-3 h-3 rounded-full bg-red-500 inline-block animate-pulse"></span>
                    <h3 class="font-bold text-sm">부평역사 주차장 관리자 관제 서버 (ADMIN SERVER)</h3>
                </div>
                <button @click="closeModal('modal-admin-server')" class="text-slate-400 hover:text-white"><i class="fa-solid fa-xmark text-lg"></i></button>
            </div>
            <div class="bg-slate-100 p-2 border-b flex space-x-2 text-xs font-bold">
                <button class="px-4 py-2 rounded-lg bg-white text-brand-main shadow-sm border">미허가 차량 조회 & SMS 발송</button>
            </div>
            <div class="p-6 overflow-y-auto space-y-6 flex-grow text-xs">
                <div class="space-y-3">
                    <h4 class="font-bold text-slate-900 text-sm">지정구역 내 미허가 차량 확인</h4>
                    <div class="border rounded-2xl overflow-hidden shadow-sm">
                        <table class="w-full text-left">
                            <thead class="bg-slate-50 font-bold border-b">
                                <tr><th class="p-4">위치</th><th class="p-4">감지 차량</th><th class="p-4">상태</th><th class="p-4">조치(API 연동)</th></tr>
                            </thead>
                            <tbody class="divide-y bg-white">
                                <tr>
                                    <td class="p-4 text-slate-600">1F 상인지정석 A-04</td>
                                    <td class="p-4 font-black text-red-600 text-sm">88루 9999 (미등록)</td>
                                    <td class="p-4"><span class="bg-red-100 text-red-700 font-bold px-2.5 py-1 rounded-md">불법 주차</span></td>
                                    <td class="p-4">
                                        <button @click="sendWarningSMS('88루 9999')" class="bg-amber-500 hover:bg-amber-600 text-white font-bold px-3 py-1.5 rounded-lg shadow-sm transition">
                                            <i class="fa-solid fa-comment-sms mr-1"></i> 경고 문자 발송
                                        </button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- 토스트 알림 -->
    <div id="toast-container" class="fixed bottom-5 right-5 z-50 flex flex-col space-y-2 pointer-events-none"></div>

    

</template>


<script setup>
import { ref, onMounted } from 'vue'

// [뷰(View) 역할 컴포넌트 임포트] - 탭 형식으로 화면을 전환하기 위해 각 페이지(탭)를 불러옵니다.
import TabHome from './components/TabHome.vue'
import TabDashboard from './components/TabDashboard.vue'
import TabFloorGuide from './components/TabFloorGuide.vue'
import TabPass from './components/TabPass.vue'
import TabNotice from './components/TabNotice.vue'
import TabMypage from './components/TabMypage.vue'
import TabInfo from './components/TabInfo.vue'
import TabAdmin from './components/TabAdmin.vue'

// [상태 관리 역할] 현재 보고 있는 탭(메뉴)을 추적하고 변경합니다.
const currentTab = ref('home')

// [상태 관리 역할] 상단 배너에 띄울 최신 공지사항을 저장합니다.
const latestNotice = ref('[공지] 부평역사 쇼핑몰 정기권 8월분 접수 중!')

const loadLatestNotice = async () => {
    try {
        const res = await fetch('http://localhost:8080/api/notices/list?type=NOTICE')
        if (res.ok) {
            const data = await res.json()
            if (data && data.length > 0) {
                latestNotice.value = data[0].title
            }
        }
    } catch(e) {}
}

onMounted(() => {
    loadLatestNotice()
})
// [상태 관리 역할] 현재 띄워져 있는 팝업(모달)의 ID를 저장합니다.
const activeModal = ref('')
// [상태 관리 역할] 현재 로그인한 사용자(상인/관리자/고객)의 정보를 담아둡니다.
const currentUser = ref(null)

// [데이터 바인딩 역할] 회원가입 폼에 입력되는 데이터를 실시간으로 담는 객체입니다.
const signupForm = ref({ userId: '', password: '', name: '', email: '', carNum: '', userType: '상인 회원' })
// [데이터 바인딩 역할] 로그인 폼에 입력되는 데이터를 실시간으로 담는 객체입니다.
const loginForm = ref({
    userId: '',
    password: '',
    userType: '상인 회원'
})

// [데이터 바인딩 역할] 상인이 손님에게 적용할 주차 할인 폼 정보를 담습니다.
const discountForm = ref({
    plate: '',
    discountType: '1시간 무료'
})

const handleDiscountSubmit = async () => {
    if (!currentUser.value) {
        alert('상인 계정으로 먼저 로그인 해주세요.');
        return;
    }
    if (currentUser.value.userType !== '상인 회원' && currentUser.value.userType !== 'ADMIN') {
        alert('주차 할인은 상인 회원만 등록할 수 있습니다!');
        return;
    }
    
    try {
        const payload = {
            shopUserId: String(currentUser.value.id),
            plate: discountForm.value.plate,
            discountType: discountForm.value.discountType
        }
        const res = await fetch('http://localhost:8080/api/discounts/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        })
        if (res.ok) {
            alert('손님 차량에 주차 할인이 성공적으로 등록되었습니다!');
            discountForm.value.plate = '';
            discountForm.value.discountType = '1시간 무료';
            closeModal('modal-discount');
        } else {
            alert('할인 등록 실패: ' + await res.text());
        }
    } catch(e) {
        alert('서버 오류 발생');
    }
}

// [통신 설정 역할] 백엔드 서버(Spring Boot)의 기본 접속 주소입니다.
const API_BASE = 'http://localhost:8080/api'

// [UI 제어 역할] 화면에 특정 팝업(모달)을 열고 닫는 함수들입니다.
const openModal = (id) => activeModal.value = id
const closeModal = (id) => activeModal.value = ''

// [비즈니스 로직 역할] 회원가입 폼 데이터를 백엔드 API로 전송하여 가입을 처리합니다.
const handleSignup = async () => {
    try {
        const res = await fetch(API_BASE + '/users/signup', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(signupForm.value)
        });
        if (res.ok) {
            const data = await res.json();
            currentUser.value = data;

            if (currentUser.value.auth === 1) currentUser.value.userType = 'ADMIN';
            else if (currentUser.value.auth === 2) currentUser.value.userType = '상인 회원';
            else currentUser.value.userType = '고객 회원';

            closeModal('modal-signup');
            alert(data.name + '님 환영합니다!');
        } else {
            alert(await res.text());
        }
    } catch (e) {
        alert('서버 연결 실패');
    }
}

const handleLogin = async () => {
    try {
        const res = await fetch(API_BASE + '/users/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(loginForm.value)
        });
        if (res.ok) {
            const data = await res.json();
            currentUser.value = data.member;
            
            // 백엔드의 auth 값(1: 관리자, 2: 상인, 3: 고객)을 프론트엔드 userType에 매핑
            if (currentUser.value.auth === 1) currentUser.value.userType = 'ADMIN';
            else if (currentUser.value.auth === 2) currentUser.value.userType = '상인 회원';
            else currentUser.value.userType = '고객 회원';

            localStorage.setItem('jwtToken', data.token); // JWT 토큰 저장
            closeModal('modal-login');
        } else {
            alert('로그인 실패: ' + await res.text());
        }
    } catch (e) {
        alert('서버 연결 실패');
    }
}

const logout = () => {
    currentUser.value = null;
    localStorage.removeItem('jwtToken');
}
</script>


<style>
body { background-color: #f8fafc; font-family: 'Pretendard', 'Noto Sans KR', sans-serif; scroll-behavior: smooth; letter-spacing: -0.015em; }
h1, h2, h3, h4, h5, h6 { letter-spacing: -0.03em; }
.font-number { font-family: 'Outfit', 'Pretendard', sans-serif; font-variant-numeric: tabular-nums; }
::-webkit-scrollbar { width: 8px; height: 8px; }
::-webkit-scrollbar-track { background: transparent; }
::-webkit-scrollbar-thumb { background: #cbd5e1; border-radius: 9999px; border: 2px solid #f8fafc; }
::-webkit-scrollbar-thumb:hover { background: #94a3b8; }
button:focus-visible, input:focus-visible, select:focus-visible { outline: 2px solid #10b981; outline-offset: 2px; border-radius: 8px; }
@keyframes fadeSlideUp { from { opacity: 0; transform: translateY(16px); } to { opacity: 1; transform: translateY(0); } }
.fade-in-up { animation: fadeSlideUp 0.5s cubic-bezier(0.16, 1, 0.3, 1) both; }
@keyframes toastIn { from { opacity: 0; transform: translateX(24px) scale(0.95); } to { opacity: 1; transform: translateX(0) scale(1); } }
.toast-item { animation: toastIn 0.35s cubic-bezier(0.16, 1, 0.3, 1) both; }
@keyframes modalPop { from { opacity: 0; transform: translateY(12px) scale(0.96); } to { opacity: 1; transform: translateY(0) scale(1); } }
.modal-panel { animation: modalPop 0.3s cubic-bezier(0.16, 1, 0.3, 1) both; }
.gnb-link { position: relative; transition: color 0.2s ease; }
.gnb-link::after { content: ""; position: absolute; left: 0; right: 0; bottom: -28px; height: 3px; background: #4f46e5; border-radius: 3px 3px 0 0; transform: scaleX(0); transition: transform 0.25s cubic-bezier(0.16, 1, 0.3, 1); }
.gnb-link:hover::after, .gnb-link.active::after { transform: scaleX(1); }
.hero-banner { background: linear-gradient(to right, rgba(15, 23, 42, 0.85), rgba(79, 70, 229, 0.5)), url('https://images.unsplash.com/photo-1519567241046-7f1543666249?auto=format&fit=crop&w=1600&q=80') center/cover; }
.surface-card { transition: all 0.3s cubic-bezier(0.16, 1, 0.3, 1); border: 1px solid rgba(226, 232, 240, 0.8); background: rgba(255, 255, 255, 0.9); }
.surface-card:hover { transform: translateY(-4px); box-shadow: 0 20px 25px -5px rgba(15, 23, 42, 0.05), 0 8px 10px -6px rgba(15, 23, 42, 0.01); border-color: #cbd5e1; }
.btn-press:active { transform: scale(0.96); }
.glass-panel { background: rgba(255, 255, 255, 0.7); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px); border: 1px solid rgba(255, 255, 255, 0.3); }
.glass-nav { background: rgba(255, 255, 255, 0.85); backdrop-filter: blur(8px); -webkit-backdrop-filter: blur(8px); border-bottom: 1px solid rgba(226, 232, 240, 0.8); }
</style>
