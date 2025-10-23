<%@ include file="../common/header.jspf"%>
<div class="container-fluid">
	<h1 class="mb-4">Administrator Panel</h1>

	<div class="card mb-4">
		<div class="card-header">Izvestaji (JasperReports)</div>
		<div class="card-body">
			<a href="<c:url value="/admin/izvestaj/prosecne-ocene"/>"
				class="btn btn-success">Izvestaj: Prosecne ocene</a> <a
				href="<c:url value="/admin/izvestaj/po-kategorijama"/>"
				class="btn btn-success">Izvestaj: Po kategorijama </a> <a
				href="<c:url value="/admin/izvestaj/po-gradovima"/>"
				class="btn btn-success">Izvestaj: Po gradovima</a>
		</div>
	</div>

	<div class="card mb-4">
		<div
			class="card-header d-flex justify-content-between align-items-center">
			<h4>Upravljanje Kategorijama</h4>
			<a href="<c:url value="/admin/kategorija/dodaj"/>"
				class="btn btn-primary"> Dodaj novu kategoriju </a>
		</div>
		<div class="card-body">
			<table class="table table-striped table-hover">
				<thead>
					<tr>
						<th>ID</th>
						<th>Naziv</th>
						<th>Opis</th>
						<th class="text-end">Akcije</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="kat" items="${kategorije}">
						<tr>
							<td>${kat.id}</td>
							<td>${kat.naziv}</td>
							<td>${kat.opis}</td>
							<td class="text-end"><a
								href="<c:url value="/admin/kategorija/izmeni/${kat.id}"/>"
								class="btn btn-warning btn-sm">Izmeni</a> <a
								href="<c:url value="/admin/kategorija/obrisi/${kat.id}"/>"
								class="btn btn-danger btn-sm"
								onclick="return confirm('Da li ste sigurni?')">Obrisi</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>

	<div class="card">
		<div
			class="card-header d-flex justify-content-between align-items-center">
			<h4>Upravljanje Salonima</h4>
			<a href="<c:url value="/admin/salon/dodaj"/>" class="btn btn-primary">
				Dodaj novi salon </a>
		</div>
		<div class="card-body">
			<table class="table table-striped table-hover">
				<thead>
					<tr>
						<th>ID</th>
						<th>Naziv</th>
						<th>Grad</th>
						<th>Adresa</th>
						<th class="text-end">Akcije</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="salon" items="${saloni}">
						<tr>
							<td>${salon.id}</td>
							<td>${salon.naziv}</td>
							<td>${salon.grad}</td>
							<td>${salon.adresa}</td>
							<td class="text-end"><a
								href="<c:url value="/admin/salon/izmeni/${salon.id}"/>"
								class="btn btn-warning btn-sm">Izmeni</a> <a
								href="<c:url value="/admin/salon/obrisi/${salon.id}"/>"
								class="btn btn-danger btn-sm"
								onclick="return confirm('Da li ste sigurni?')">Obrisi</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>
</div>

<%@ include file="../common/footer.jspf"%>

