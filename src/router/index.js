import { createRouter, createWebHistory } from 'vue-router';
import member from './member/member';

const router = createRouter({
    history: createWebHistory(),
    routes: [
        ...member
    ]
});

export default router;