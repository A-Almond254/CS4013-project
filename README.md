# CS4013-project
MnR- is Module and Result so its containing Module and Result classes.

## Students and Programmes - 25455702

This section adds students and programmes, registers students on programmes and saves and loads them as CSV files. 

### Classes
- 'model/Student' - a student with ID, name, optional email and programme
- 'model/Programme' - a programme with a code and name
- 'service/StudentService' - adds, finds and refisters students
- 'service/ProgrammeService' - adds and finds programmes
- 'service/CsvRepository' - loads and saves 'programmes.csv' and 'students.csv'

  ### CSV files (in'csv-demo/')
  -'programmes.csv': 'code,programmeName'
  -'students.csv': 'id,name,programmeCode'

  ### Running the tests
  Tests are in 'Main application/test/StudentServiceTest.java' and use JUnit in VSCode, open the
  Testing panel and run 'StudentServiceTest'.
