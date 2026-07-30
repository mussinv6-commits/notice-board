<template>
  <div class="signup-container">
    
    <div class="form-wrapper">
      <div class="logo-box">
        <img src="../assets/logo.png" alt="로고" />
      </div>

      <div class="center">
        <table border="1">
          <tbody>
            <!-- 회원 구분 선택 -->
            <tr>
              <th>회원 구분</th>
              <td>
                <input type="radio" id="user" value="USER" name="role" v-model="role" />
                <label for="user">일반 회원</label>

                <input type="radio" id="seller" value="SELLER" name="role" v-model="role" />
                <label for="seller">상인 회원</label>
              </td>
            </tr>

            <!-- 상인 선택 시에만 보이는 칸 -->
            <tr v-if="role === 'SELLER'">
              <th>점포명</th>
              <td><input type="text" v-model="storeName" placeholder="스시" /></td>
            </tr>
            <tr v-if="role === 'SELLER'">
              <th>점포 번호</th>
              <td><input type="text" v-model="storeNumber" placeholder="A-102호" /></td>
            </tr>

            <!-- 아이디 -->
            <tr>
              <th>아이디</th>
              <td>
                <input type="text" id="id" size="20" placeholder="아이디" v-model="userid" /><br />
                <p id="idcheck" style="font-size: 8px"></p>
                <button type="button" id="id_chk_btn" @click="checkId">id 확인</button>
              </td>
            </tr>

            <!-- 패스워드 -->
            <tr>
              <th>패스워드</th>
              <td><input type="password" size="20" placeholder="비밀번호" v-model="password" /></td>
            </tr>

            <!-- 패스워드 재확인 -->
            <tr>
              <th>패스워드 재확인</th>
              <td><input type="password" size="20" placeholder="비밀번호 확인" v-model="passwordConfirm" /></td>
            </tr>

            <!-- 이름 -->
            <tr>
              <th>이름</th>
              <td><input type="text" size="20" placeholder="이름" v-model="name" /></td>
            </tr>

            <!-- 이메일 -->
            <tr>
              <th>이메일</th>
              <td><input type="text" size="20" placeholder="asdfg123@naver.com" v-model="email" /></td>
            </tr>

            <!-- 차량번호 등록 여부 -->
            <tr>
              <th>차량번호 등록 여부</th>
              <td>
                <input type="checkbox" id="caruser" v-model="car" />
                <label for="caruser">차량번호 등록하기</label>
              </td>
            </tr>

            <tr v-if="car">
              <th>차량번호</th>
              <td><input type="text" v-model="carnum" placeholder="123가4567" /></td>
            </tr>

            <!-- 회원가입 버튼 -->
            <tr>
              <td colspan="2" align="center">
                <input type="button" value="회원가입" @click="signup"/>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

  </div>
</template>

<script>
import axios from 'axios';

export default {
  data() {
    return {
      // 1. 회원 구분 및 상인용 정보
      role: "USER",       // 기본값: 일반 회원
      storeName: "",     // 점포명
      storeNumber: "",   // 점포 번호

      // 2. DB 컬럼명 명칭과 통일된 변수들
      userid: "",        // 아이디 (user_id)
      password: "",       // 비밀번호 (password)
      passwordConfirm: "",// 비밀번호 재확인
      name: "",           // 이름 (name)
      email: "",          // 이메일 (email)

      // 3. 차량 등록 정보
      car: false,         // 차량등록 체크박스 (true / false)
      carnum: "",        // 차량번호 (car_num)

      // 4. 성별
      gender: "N",
    };
  },
  methods: {
    signup() {
      alert("로그인 페이지로 이동합니다!");
      this.$router.push('/login');
    }
  }
};
</script>

<style>
@import "../assets/css/signup.css";
</style>