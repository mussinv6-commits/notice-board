<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>로그인</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Bootstrap Icons -->
<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<!-- jQuery -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<!-- Cookie -->
<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-cookie/1.4.1/jquery.cookie.min.js"></script>

<style>
body{
    background: linear-gradient(135deg,#74b9ff,#dfe6e9);
    min-height:100vh;
}

.login-box{
    max-width:450px;
    margin:auto;
    margin-top:8%;
}

.card{
    border:none;
    border-radius:20px;
    box-shadow:0 10px 25px rgba(0,0,0,.2);
}

.logo{
    font-size:60px;
}

.form-control{
    height:48px;
}

.btn{
    height:48px;
    font-size:18px;
}

.footer{
    font-size:14px;
}
</style>

</head>
<body>

<div class="container">

    <div class="login-box">

        <div class="card">

            <div class="card-body p-5">

                <div class="text-center mb-4">

                    <div class="logo">
                        <i class="bi bi-person-circle text-primary"></i>
                    </div>

                    <h2 class="fw-bold text-primary">
                        로그인
                    </h2>

                    <p class="text-secondary">
                        아이디와 비밀번호를 입력하세요.
                    </p>

                </div>

                <form action="loginAf.jsp" method="post">

                    <div class="mb-3">
                        <label class="form-label">
                            아이디
                        </label>

                        <input
                            type="text"
                            class="form-control"
                            id="id"
                            name="id"
                            placeholder="아이디 입력">
                    </div>

                    <div class="mb-3">

                        <label class="form-label">
                            비밀번호
                        </label>

                        <input
                            type="password"
                            class="form-control"
                            name="pw"
                            value="1234"
                            placeholder="비밀번호 입력">

                    </div>

                    <div class="form-check mb-4">

                        <input
                            class="form-check-input"
                            type="checkbox"
                            id="chk_save_id">

                        <label
                            class="form-check-label"
                            for="chk_save_id">

                            아이디 저장

                        </label>

                    </div>

                    <div class="d-grid">

                        <button
                            class="btn btn-primary"
                            type="submit">

                            <i class="bi bi-box-arrow-in-right"></i>
                            로그인

                        </button>

                    </div>

                </form>

                <hr>

                <div class="text-center footer">

                    아직 회원이 아니신가요?

                    <br><br>

                    <a href="regi.jsp"
                       class="btn btn-outline-success">

                        회원가입

                    </a>

                </div>

            </div>

        </div>

    </div>

</div>

<script>

// 쿠키에서 저장된 아이디 가져오기
let user_id = $.cookie("user_id");

if(user_id != null){

    $("#id").val(user_id);

    $("#chk_save_id").prop("checked",true);

}

// 체크박스 클릭
$("#chk_save_id").click(function(){

    if($(this).is(":checked")){

        if($("#id").val().trim()==""){

            alert("아이디를 입력하세요.");

            $(this).prop("checked",false);

            return;
        }

        $.cookie(
            "user_id",
            $("#id").val().trim(),
            {
                expires:7,
                path:"/"
            }
        );

    }else{

        $.removeCookie(
            "user_id",
            {
                path:"/"
            }
        );

    }

});

</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>