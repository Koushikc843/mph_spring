<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignIn</title>
<link href="style.css" rel="stylesheet">

</head>
<body>
<jsp:include page="menu.jsp"></jsp:include>
<jsp:include page="style.jsp"></jsp:include>
	<h3>SignIn</h3>
	<div>
		<form action="dologin" method="post">
			<div>
				<label>Login</label> <input type="text" name="lg">
			</div>
			<div>
				<label>Password</label> <input type="password" name="pw">
			</div>
			<div>
				<button>Submit</button>
			</div>
			
			<h3>${msg}</h3>
		</form>
	</div>


</body>
</html>