import { Component, OnInit } from '@angular/core';
import { Employee } from './employee';
import { EmployeeserviceService } from './employeeservice.service';
import { HttpErrorResponse } from '@angular/common/http';
import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css'],
})
export class AppComponent implements OnInit {
  private allEmployees: Employee[] = [];
  employeeList: Employee[] | undefined;

  public editEmployee: Employee | undefined;
  public deleteEmployee: Employee | undefined;

  constructor(private employees: EmployeeserviceService) { }

  ngOnInit(): void {
    this.getEmployees();
  }

  public getEmployees(): void {
    this.employees.getEmployees().subscribe({
      next: (response: Employee[]) => {
        this.employeeList = response;
        this.allEmployees = response;
      },
      error: (error: HttpErrorResponse) => alert(error.message),
    });
  }

  public onAddEmployee(addForm: NgForm): void {
    document.getElementById('add-employee-form')?.click();
    this.employees.addEmployees(addForm.value).subscribe({
      next: () => {
        this.getEmployees();
        addForm.reset();
      },
      error: (error: HttpErrorResponse) => {
        alert(error.message);
        addForm.reset();
      },
    });
  }


  public onUpdateEmployee(employee: Employee): void {
    this.employees.updateEmployees(employee).subscribe({
      next: () => this.getEmployees(),
      error: (error: HttpErrorResponse) => alert(error.message),
    });
  }

  public onDeleteEmployee(employeeId: number): void {
    this.employees.deleteEmployees(employeeId).subscribe({
      next: () => this.getEmployees(),
      error: (error: HttpErrorResponse) => alert(error.message),
    });
  }

  public searchEmployees(key: string): void {
    const term = key.trim().toLowerCase();
    if (!term) {
      this.employeeList = this.allEmployees;
      return;
    }
    this.employeeList = this.allEmployees.filter(employee =>
      employee.name.toLowerCase().includes(term) ||
      employee.email.toLowerCase().includes(term) ||
      employee.phone.toLowerCase().includes(term) ||
      employee.jobTitle.toLowerCase().includes(term)
    );
  }

  public onOpenModal(employee: Employee, mode: string): void {
    if (mode === 'edit') {
      this.editEmployee = employee;
    }
    if (mode === 'delete') {
      this.deleteEmployee = employee;
    }
  }
}
