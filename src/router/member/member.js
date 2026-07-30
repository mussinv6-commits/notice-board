// src/router/member/member.js
import login from '../../components/member/login.vue'; 
import singup from '../../components/singup.vue'; // ✅ 파일 탐색기의 singup.vue 경로와 일치

export default [
    { 
        path: '/',
        name: 'login',
        component: login
    },  
    {
        path: '/singup',
        name: 'singup', // ✅ login.vue의 signup() 메서드와 이름을 일치시켜야 합니다.
        component: singup
    }
]