import "../styles/DashboardCard.css";

function DashboardCard({ title, value, icon, color }) {
  return (
    <div className="dashboard-card">

      <div className="card-icon">
        <i
          className={icon}
          style={{ color }}
        ></i>
      </div>

      <div>
        <h6>{title}</h6>
        <h3>{value}</h3>
      </div>

    </div>
  );
}
<div className="row mt-4">

    <div className="col-md-3">

        <DashboardCard

            title="Employees"

            value="25"

            icon="bi bi-people-fill"

            color="#0d6efd"

        />

    </div>

    <div className="col-md-3">

        <DashboardCard

            title="Departments"

            value="6"

            icon="bi bi-building"

            color="green"

        />

    </div>

    <div className="col-md-3">

        < DashboardCard

            title="Salary"

            value="₹8.7L"

            icon="bi bi-currency-rupee"

            color="orange"

        />

    </div>

    <div className="col-md-3">

        < DashboardCard

            title="Active"

            value="25"

            icon="bi bi-person-check-fill"

            color="red"

        />

    </div>

</div>
export default DashboardCard;