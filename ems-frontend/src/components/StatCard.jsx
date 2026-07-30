function StatCard({ title, value, icon, color }) {
    return (
        <div className="card shadow-sm border-0 h-100">
            <div className="card-body d-flex justify-content-between align-items-center">
                <div>
                    <p className="text-muted mb-1">{title}</p>
                    <h3 className="fw-bold">{value}</h3>
                </div>
                <div className="rounded-circle d-flex align-items-center justify-content-center" style={{ width: 48, height: 48, background: color, color: "white" }}>
                    <i className={icon}></i>
                </div>
            </div>
        </div>
    );
}

export default StatCard;
