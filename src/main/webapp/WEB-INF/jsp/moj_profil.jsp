<%@ include file="common/header.jspf"%>

<div class="container">
	<div class="row">
		<div class="col-md-4">
			<div class="card">
				<div class="card-header">
					<h4>Moj Profil</h4>
				</div>
				<div class="card-body">
					<p>
						<strong>Korisnicko ime:</strong> ${korisnik.username}
					</p>
					<p>
						<strong>Ime:</strong> ${korisnik.ime}
					</p>
					<p>
						<strong>Prezime:</strong> ${korisnik.prezime}
					</p>
					<p>
						<strong>Uloga:</strong> ${korisnik.uloga}
					</p>
				</div>
				<div class="card-footer">
					<a href="#" class="btn btn-secondary btn-sm">Promeni lozinku</a>
				</div>
			</div>
		</div>

		<div class="col-md-8">
			<h4>Moje Recenzije</h4>

			<c:if test="${empty recenzije}">
				<div class="alert alert-info">Jos uvek niste ostavili nijednu
					recenziju.</div>
			</c:if>

			<div class="list-group">
				<c:forEach var="rec" items="${recenzije}">
					<div
						class="list-group-item list-group-item-action flex-column align-items-start">
						<div class="d-flex w-100 justify-content-between">
							<h5 class="mb-1">
								<a href="<c:url value="/salon/${rec.salon.id}"/>">${rec.salon.naziv}</a>
							</h5>
							<span class="text-warning">Moja ocena: ${rec.ocena}/5</span>
						</div>
						<p class="mb-1">${rec.komentar}</p>
						<small class="text-muted"> <fmt:formatDate
								value="${rec.datumKreiranja}" pattern="dd.MM.yyyy." />
						</small>
					</div>
				</c:forEach>
			</div>
		</div>
	</div>
</div>

<%@ include file="common/footer.jspf"%>