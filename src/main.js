// src/main.js
import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import router from './router' // ✅ index.js는 파일명을 생략하고 ./router 만 적으시면 됩니다.

const app = createApp(App)
app.use(router)
app.mount('#app')