import { createWebHistory, createRouter } from 'vue-router';
import member from '@/member/member.js'; 
import Login from '../components/login.vue';

const router = createRouter({
    history: createWebHistory(),
    routes: [
        {
            path: '/',
            name: 'Home',
            component: () => import('@/components/regi.vue')
        },
        {
            path: '/login',      
            name: 'Login',
            component: Login
        },
        ...member,
    ]
});

export default router;