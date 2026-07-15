<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>메인 페이지</title>
<style>
/* 슬라이더 전체 박스 설정 */
.slider-container {
    position: relative;
    width: 600px;      /* 원하시는 가로 크기로 변경 가능 */
    height: 400px;     /* 원하시는 세로 크기로 변경 가능 */
    overflow: hidden;
    margin: 20px 0;
    border-radius: 8px; 
}

/* 개별 슬라이드 (기본 투명도 0으로 숨김) */
.slide {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    opacity: 0;
    transition: opacity 1s ease-in-out; /* 1초 동안 부드럽게 전환 */
    z-index: 1;
}

/* 활성화된 슬라이드 (화면에 표시) */
.slide.active {
    opacity: 1;
    z-index: 2;
}

/* 이미지 스타일 채우기 */
.slide img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}
</style>
</head>
<body>

    <h1>로그인에 성공했습니다</h1>


    <div class="slider-container">
        <div class="slide active"><img src="images/1.jpg" alt="이미지 1"></div>
        <div class="slide"><img src="images/2.jpg" alt="이미지 2"></div>
        <div class="slide"><img src="images/3.jpg" alt="이미지 3"></div>
        <div class="slide"><img src="images/4.jpg" alt="이미지 4"></div>
    </div>

<script type="text/javascript">
document.addEventListener("DOMContentLoaded", function() {
    const slides = document.querySelectorAll(".slide");
    let currentIndex = 0;

    function nextSlide() {
        // 현재 슬라이드 제거
        slides[currentIndex].classList.remove("active");
        
        // 다음 이미지 계산 (0 ~ 3 순환)
        currentIndex = (currentIndex + 1) % slides.length;
        
        // 다음 슬라이드 표시
        slides[currentIndex].classList.add("active");
    }

    // 4000ms = 4초마다 반복 작동
    setInterval(nextSlide, 4000);
});
</script>

</body>
</html>
