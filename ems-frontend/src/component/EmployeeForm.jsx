

// import { useState } from "react";
// import EmployeeForm from "../components/EmployeeForm";

// function EmployeeForm() {

//     const [employee, setEmployee] = useState({ firstName: "", lastName: "", email: "", designation: "", salary: "" });

//     function handleChange(e){ setEmployee({ ...employee, [e.target.name]:e.target.value });

//     }

//     return(

//         <div className="card p-4">

//             <h3>Add Employee</h3> <br/>

//             <input className="form-control mb-3" placeholder="First Name" name="firstName" value={employee.firstName} onChange={handleChange} />

//             <input className="form-control mb-3" placeholder="Last Name" name="lastName" value={employee.lastName} onChange={handleChange} />

//             <input className="form-control mb-3" placeholder="Email" name="email" value={employee.email} onChange={handleChange} />

//             <input className="form-control mb-3" placeholder="Designation" name="designation" value={employee.designation} onChange={handleChange} />

//             <input className="form-control mb-3"  placeholder="Salary" name="salary" value={employee.salary} onChange={handleChange} />

//             {/* <button className="btn btn-success"> Save Employee </button> */}

//             <button className="btn btn-primary" onClick= { ()=> setShowForm(true) }> Add Employee </button>

//         </div>
//     );
// }

// export default EmployeeForm;