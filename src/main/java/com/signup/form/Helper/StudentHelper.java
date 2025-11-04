package com.signup.form.Helper;

import com.signup.form.dto.StudentDto;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class StudentHelper {

    //file is of excel file
    public boolean checkExcelFormat(MultipartFile multipartFile){
        String contentType = multipartFile.getContentType();
        return contentType
                .equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    }

    //convert excel to List of Student
    public List<StudentDto> convertToListOfStudentDto(InputStream in){
        List<StudentDto> studentDtoList = new ArrayList<>();
        try( XSSFWorkbook workbook = new XSSFWorkbook(in)) {
            XSSFSheet sheet = workbook.getSheet("Sheet1");
            if(sheet == null){
                throw new RuntimeException("Sheet is null");
            }
            int rowNumber=0;
            Iterator<Row> iterator = sheet.iterator();
            while (iterator.hasNext()){
                Row row = iterator.next();
                if(rowNumber==0){
                    rowNumber++;
                    continue;
                }
                Iterator<Cell> cells = row.iterator();
                int cid = 0;
                StudentDto studentDto = new StudentDto();
                while(cells.hasNext()){
                    Cell next = cells.next();
                    switch (cid){
                        case 0:
                            studentDto.setStudentId((int) next.getNumericCellValue());
                            break;
                        case 1:
                            studentDto.setStudentName(next.getStringCellValue());
                            break;
                        case 2:
                            studentDto.setStudentDesc(next.getStringCellValue());
                            break;
                        case 3:
                            studentDto.setStudentAddress(next.getStringCellValue());
                            break;
                        case 4:
                            studentDto.setStudentAge((int)next.getNumericCellValue());
                            break;
                        default:
                            break;

                    }
                    cid++;
                }
                studentDtoList.add(studentDto);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return studentDtoList;
    }
}
