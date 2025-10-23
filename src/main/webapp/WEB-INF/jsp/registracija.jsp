<%@ include file="common/header.jspf"%>

<div class="row justify-content-center">
	<div class="col-md-6 col-lg-5">
		<h2 class="text-center mb-4">Registracija novog korisnika</h2>

		<c:if test="${not empty errorMessage}">
			<div class="alert alert-danger" role="alert">${errorMessage}</div>
		</c:if>

		<form:form modelAttribute="korisnik" action="/registracija"
			method="post">
			<div class="mb-3">
				<label for="ime" class="form-label">Ime</label>
				<form:input path="ime" cssClass="form-control" id="ime"
					required="true" />
			</div>
			<div class="mb-3">
				<label for="prezime" class="form-label">Prezime</label>
				<form:input path="prezime" cssClass="form-control" id="prezime"
					required="true" />
			</div>
			<hr>
			<div class="mb-3">
				<label for="username" class="form-label">Korisnicko ime</label>
				<form:input path="username" cssClass="form-control" id="username"
					required="true" />
			</div>
			<div class="mb-3">
				<label for="password" class="form-label">Lozinka</label>
				<form:password path="password" cssClass="form-control" id="password"
					required="true" />
			</div>

			<button type="submit" class="btn btn-success w-100">Registruj
				se</button>
		</form:form>

		<div class="text-center mt-3">
			<p>
				Vec imate nalog? <a href="<c:url value="/login"/>">Prijavite se</a>
			</p>
		</div>
	</div>
</div>

<%@ include file="common/footer.jspf"%>