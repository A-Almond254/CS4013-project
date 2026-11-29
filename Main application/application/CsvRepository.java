CsvRepository repo = new CsvRepository("csv-demo");
repo.loadProgrammes(programmeService);
repo.loadStudents(studentService, programmeService);
