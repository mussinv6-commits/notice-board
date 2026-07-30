// autoplay : 설정한 시간마다 자동 사진 넘기기
// navigation : 좌우 화살표 버튼
// pagination : 아래쪽에 현재 사진 위치를 보여주는 점

<script setup>
import {Swiper, SwiperSlide} from 'swiper/vue'
import  {Autoplay, Navigation, Pagination} from 'swiper/modules'


import 'swiper/css'
import 'swiper/css/navigation'
import 'swiper/css/pagination'

//이미지를 가져와서 변수에 저장
import swipe1 from '@/assets/main1.jpg';
import swipe2 from '@/assets/main2.jpg';
import swipe3 from '@/assets/main3.jpg';
import swipe4 from '@/assets/main4.jpg';
import { computed } from 'vue'

//이미지들 배열로 저장
const swipes = [swipe1, swipe2, swipe3, swipe4]

// 사용할 기능들 저장
const modules = [Autoplay, Navigation, Pagination]

//스크롤 진행율 0~100 / 초기값 = 0
const scroll = ref(0)

// computed() : 실시간 자동 계산
// `(백틱) : $() 안에 있는 값을 계산해서 넣어준다
const footerStyle = computed(() => ({
  bottom: `calc(-320px + ${scrollProgress.value * 3.2}px)`,
}))

// event : 이벤트 정보를 받는 변수  / event.detay : 마우스 휠을 얼마나 굴렸는지 나타내는 값
function handleWheel(event){
    scroll.value = Math.max( 0,  Math.min(100, scroll.value + event.deltay * 0.08)  )
}

</script>


<template>
    <div class="head">
    <header>
        <h3 style="text-align: left;">부평 역사 쇼핑몰</h3>
       <span class="navi">
        <a href="#">정기권 신청</a>&nbsp;
        <a href="#">주차장 이용안내</a>&nbsp;
        <a href="#">알림</a>&nbsp;
        <a href="#">자유게시판</a>&nbsp;

        <button type="button">login</button>&nbsp;
        <button type="button">logout</button>

       </span>

       <br>
        <hr>
    </header>


  <!--
      modules: 사용할 Swiper 기능
      slides-per-view: 한 번에 보여줄 사진 수
      loop: 마지막 다음에 처음으로 돌아갈지 여부
      speed: 넘어가는 애니메이션 시간
      autoplay: 3초마다 자동으로 넘기기           
             delay단위는 ms
             disableOnInteraction : 사용자의 조작으로 재생을 끌 수 있는지
      navigation: 좌우 화살표 표시           :navigation="true"
      pagination: 아래쪽 클릭 가능한 점 표시

    -->

    <main id="main">
      <Swiper
        :modules="modules"  
        effect="slide"
        direction="horizontal"             
        :slides-per-view='1'    
        :loop="true"
        :speed="1000"
        :autoplay="{
            delay: 3000,                    
            disableOnInteraction: false     
        }"
        :pagination="{ clickable: true}"    
        class="main-swiper1">
        <SwiperSlide
        v-for="(image, index) in swipes"
        :key="image">
    <img 
    :src="image"
    :alt="부평"/>
    </SwiperSlide>
    </Swiper>
    

    
    </main>


    <footer id="footer">
        <span></span>
    </footer>


    </div>
</template>


<script>
export default{
data() {
    return {
        
    }
},
methods: {
   
},
}
</script>

<style>
#main{
   width: 100%;
   overflow: hidden;    /*크기가 넘치면 처리하는 속성?*/
   
}
#footer{
    width: 100%;
    height: 50px;
    background-color: aquamarine;
}
</style>