<template>

   

    <table>
        <thead >
            <tr  >
                <th colspan="2">Login</th>
            </tr>
        </thead>
           
        <tbody>
            <tr >
                <th>로그인유형</th>
          
                <td>
                    <select v-model="login_type">
                        <option value="">로그인 유형 선택</option>
                        <option value="user">일반 회원</option>
                        <option value="seller">상인</option>
                        <option value="admin">관리자</option>
                    </select>
                </td>
            </tr>

            <tr>
                <th>아이디</th>
                <td>
                    <input type="text" placeholder="아이디" v-model="user_id">
                </td>
                
            </tr>

            <tr>
                <th>비밀번호</th>
                <td>
                    <input type="password" placeholder="비밀번호" v-model="password">
                </td>
            </tr>
            <tr>
                <td colspan="2" class="button-container">
                    <button @click="login">로그인</button>&nbsp;
                
                    <button @click="signup">회원가입</button>
                </td>
            </tr>
        </tbody>

    </table>
</template>

<script>

export default {
    data() {
        return {
            login_type: '',
            user_id: '',
            password: ''
        };
    },
    methods: {
        
        login() {
            // 로그인 로직 구현 : 공백 방지
            const hasId = this.user_id.trim() !== '';
            const hasPassword = this.password.trim() !== '';
            
            if (!hasId && !hasPassword) {
                alert('아이디와 비밀번호를 입력해주세요.');
                return;
            }
             else if (hasId && !hasPassword) {
                alert('비밀번호를 입력해주세요.');
                return;
            }
            else if (!hasId && hasPassword) {
                alert('아이디를 입력해주세요.');
                return;
            }

            console.log('로그인 성공', ' 회원님 환영합니다');
           
        },
        signup() {
            // 회원가입 페이지로 이동
           
            alert(`회원가입`);
            this.$router.push({ name: 'singup' });
        }
    }
};
</script>


<style scoped>
/* 1. 테이블을 화면 중앙에 배치 & 텍스트 전체 중앙 정렬 */
table {
    border-collapse: collapse;
    width: 500px;
    border: 1px solid #ddd;
    margin: 30px auto; /* 상하 여백 30px, 좌우 자동(중앙 정렬) */
    text-align: center; /* 테이블 내부 글자 및 입력창 중앙 정렬 */
}

/* 2. 헤더 스타일 */
#login_type {
    width: 100%;
    border: 1px solid #ddd;
    padding: 8px;
    text-align: center;
}

/* 3. 테이블 셀 여백 설정 */
th, td {
    padding: 10px;
    border: 1px solid #ddd;
}

/* 4. 입력창 및 셀렉트 박스 내부 텍스트 중앙 정렬 */
input, select {
    text-align: center;
    padding: 5px;
}

/* 5. 버튼이 위치한 셀만 '왼쪽 정렬' 배치 */
.button-container {
    text-align: center;
    button {
        padding: 8px 16px;
        margin: 5px;
        background-color: #4CAF50;
        color: white;
        border: none;
        cursor: pointer;
    }
}
</style>
