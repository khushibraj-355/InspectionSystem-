MANUFACTURING PRODUCT INSPECTION SYSTEM
B25CS35 | Group G17 | Problem 05 | III Semester A
Eden Flavia R and Khushi B

RUN (JDK 11 or newer, from this folder)
                   macOS / Linux      Windows
Type your input    sh run.sh          run.bat
Three test cases   sh run.sh test     run.bat test

EXAMPLE INPUT
50 2
5
49 51 53 48 47

FILES
src/app          Main: reads input and prints results
src/service      Inspector: checks input and classifies each component
src/model        InspectionStatus: ACCEPTED and REJECTED
src/exception    InvalidMeasurementException
tests/           Three test inputs and their outputs
report/          Project report (PDF and Word)
