<%@ include file="common/header.jspf"%>

<div class="row justify-content-center">
	<div class="col-md-6 col-lg-4">

		<h2 class="text-center mb-4">Prijava na sistem</h2>

		<c:if test="${not empty errorMessage}">
			<div class="alert alert-danger" role="alert">${errorMessage}</div>
		</c:if>
		<c:if test="${not empty logoutMessage}">
			<div class="alert alert-success" role="alert">${logoutMessage}
			</div>
		</c:if>
		<c:if test="${param.registrationSuccess == 'true'}">
			<div class="alert alert-success" role="alert">Uspesno ste se
				registrovali! Mozete se prijaviti.</div>
		</c:if>

		<form action="<c:url value='/login-process'/>" method="post">
			<input type="hidden" name="${_csrf.parameterName}"
				value="${_csrf.token}" />
			<div class="mb-3">
				<label for="username" class="form-label">Korisnicko ime</label> <input
					type="text" class="form-control" id="username" name="username"
					required>
			</div>
			<div class="mb-3">
				<label for="password" class="form-label">Lozinka</label> <input
					type="password" class="form-control" id="password" name="password"
					required>
			</div>

			<button type="submit" class="btn btn-primary w-100">Prijavi
				se</button>
		</form>

		<div class="text-center mt-3">
			<p>
				Nemate nalog? <a href="<c:url value="/registracija"/>">Registrujte
					se</a>
			</p>
		</div>
	</div>
</div>

<%@ include file="common/footer.jspf"%>