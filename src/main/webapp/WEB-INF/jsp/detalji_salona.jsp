<%@ include file="common/header.jspf"%>

<div class="container">

	<div class="row mb-4">
		<div class="col-md-6">
			<c:choose>
				<c:when test="${not empty salon.putanjaSlike}">
					<img src="<c:url value='${salon.putanjaSlike}'/>"
						class="img-fluid rounded shadow" alt="${salon.naziv}">
				</c:when>
				<c:otherwise>
					<img src="https://via.placeholder.com/600x400?text=Beauty+Salon"
						class="img-fluid rounded shadow" alt="Placeholder">
				</c:otherwise>
			</c:choose>
		</div>
		<div class="col-md-6">
			<h1>${salon.naziv}</h1>

			<h2>
				Prosecna ocena: <span class="text-warning"> <fmt:formatNumber
						value="${prosecnaOcena}" maxFractionDigits="1"
						minFractionDigits="1" /> / 5.0
				</span> <small class="text-muted fs-5">(${recenzije.size()}
					recenzija)</small>
			</h2>

			<p class="lead">${salon.opis}</p>
			<ul class="list-group list-group-flush">
				<li class="list-group-item"><strong>Adresa:</strong>
					${salon.adresa}, ${salon.grad}</li>
				<li class="list-group-item"><strong>Telefon:</strong>
					${salon.telefon}</li>
				<li class="list-group-item"><strong>Kategorije:</strong> <c:forEach
						var="kat" items="${salon.kategorije}">
						<span class="badge bg-secondary me-1">${kat.naziv}</span>
					</c:forEach></li>
			</ul>
		</div>
	</div>

	<hr class="my-4">

	<div class="row">

		<div class="col-md-5">
			<h3>Ostavi recenziju</h3>

			<security:authorize access="!isAuthenticated()">
				<div class="alert alert-info">
					Morate biti <a href="<c:url value="/login"/>">prijavljeni</a> da
					biste ostavili recenziju.
				</div>
			</security:authorize>

			<security:authorize access="isAuthenticated()">
				<div class="card card-body">
					<form:form modelAttribute="novaRecenzija"
						action="/recenzija/dodaj/${salon.id}" method="post">

						<div class="mb-3">
							<label for="ocena" class="form-label">Vasa ocena (1-5)</label>
							<form:select path="ocena" cssClass="form-select" id="ocena">
								<form:option value="5">5 zvezdica (Odlicno)</form:option>
								<form:option value="4">4 zvezdice (Vrlo dobro)</form:option>
								<form:option value="3">3 zvezdice (Dobro)</form:option>
								<form:option value="2">2 zvezdice (Lose)</form:option>
								<form:option value="1">1 zvezdica (Veoma lose)</form:option>
							</form:select>
						</div>
						<div class="mb-3">
							<label for="komentar" class="form-label">Vas komentar</label>
							<form:textarea path="komentar" cssClass="form-control"
								id="komentar" rows="4" />
						</div>
						<button type="submit" class="btn btn-primary">Postavi
							recenziju</button>
					</form:form>
				</div>
			</security:authorize>
		</div>

		<div class="col-md-7">
			<h3>Komentari korisnika</h3>

			<c:if test="${empty recenzije}">
				<p>Ovaj salon jos uvek nema recenzija. Budite prvi!</p>
			</c:if>

			<div class="list-group">
				<c:forEach var="rec" items="${recenzije}">
					<div
						class="list-group-item list-group-item-action flex-column align-items-start">
						<div class="d-flex w-100 justify-content-between">
							<h5 class="mb-1">
								<span class="text-primary">${rec.korisnik.username}</span>
							</h5>
							<span class="text-warning">Ocena: ${rec.ocena}/5</span>
						</div>
						<p class="mb-1">${rec.komentar}</p>
						<small class="text-muted"> <fmt:formatDate
								value="${rec.datumKreiranja}" pattern="dd.MM.yyyy. u HH:mm" />
						</small>
					</div>
				</c:forEach>
			</div>
		</div>
	</div>
</div>

<%@ include file="common/footer.jspf"%>