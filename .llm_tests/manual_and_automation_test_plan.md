**Test Plan for Migrated Java Project**

### Unit Test Inventory

| Class/Function | Description | Assert |
| --- | --- | --- |
| `AttendanceService.markAttendance` | Marks attendance for an employee | AttendanceDTO is created and saved successfully |
| `AttendanceService.getAttendanceById` | Retrieves attendance by ID | AttendanceDTO is retrieved correctly |
| `DocumentService.uploadDocument` | Uploads a document for an employee | DocumentDTO is created and saved successfully |
| `DocumentService.listByEmployee` | Lists documents by employee ID | List of DocumentDTOs is retrieved correctly |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendance API | Mark attendance, get attendance by ID, get attendance by employee and date | 200 OK for all requests |
| Document API | Upload document, list documents by employee | 201 Created for upload, 200 OK for list |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendance CRUD | Create, read, update, delete attendance | 200 OK for all operations |
| Document CRUD | Create, read, update, delete document | 201 Created for create, 200 OK for read, update, delete |

### Manual Test Cases

#### Top User Flows

| Test Case | Description | Steps | Expected Result |
| --- | --- | --- | --- |
| Mark Attendance | Mark attendance for an employee | 1. Log in as employee 2. Click "Mark Attendance" button 3. Fill in attendance details | Attendance is marked successfully |
| Get Attendance | Get attendance by ID | 1. Log in as employee 2. Click "Get Attendance" button 3. Enter employee ID | Attendance is retrieved correctly |
| Upload Document | Upload document for an employee | 1. Log in as employee 2. Click "Upload Document" button 3. Select file and fill in details | Document is uploaded successfully |
| List Documents | List documents by employee | 1. Log in as employee 2. Click "List Documents" button 3. Enter employee ID | List of documents is retrieved correctly |

### Version-Migration Focus

| Test Case | Description | Reason for Focus |
| --- | --- | --- |
| Attendance API | Mark attendance, get attendance by ID, get attendance by employee and date | Dependency version changes may affect attendance service |
| Document API | Upload document, list documents by employee | Runtime version changes may affect document service |
| Attendance CRUD | Create, read, update, delete attendance | Changes in attendance service may affect CRUD operations |
| Document CRUD | Create, read, update, delete document | Changes in document service may affect CRUD operations |