package com.adz.adzimpression.service.kibana.kibanaformula;

import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.repository.KibanaFormulaArchiveRepository;
import com.opencsv.CSVWriter;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MailReport {

    private final KibanaFormulaArchiveRepository repository;
    private final JavaMailSender mailSender;

//    public byte[] generateCsv(List<KibanaFormulaArchive> kibanaFormulaArchiveList) throws IOException {
//        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//        OutputStreamWriter writer = new OutputStreamWriter(outputStream);
//
//        // Write header
//        writer.write("campaignId,totalClicks,totalRequest\n");
//
//        // Write rows
//        for (KibanaFormulaArchive kibanaFormulaArchive : kibanaFormulaArchiveList) {
//            writer.write(String.format("%d,%d,%s,%d\n",
//                    kibanaFormulaArchive.getCampaignId(),
//                    kibanaFormulaArchive.getTotalClicks(),
//                    kibanaFormulaArchive.getTotalRequest()
//            ));
//        }
//
//        writer.flush();
//        return outputStream.toByteArray();
//    }



    public byte[] generateCsvWithOpenCsv(List<KibanaFormulaArchive> kibanaFormulaArchiveList) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        OutputStreamWriter streamWriter = new OutputStreamWriter(outputStream);
        CSVWriter csvWriter = new CSVWriter(streamWriter);

        // Header
        csvWriter.writeNext(new String[]{"campaignId", "totalClicks", "totalRequest"});

        // Rows
        for (KibanaFormulaArchive kibanaFormulaArchive : kibanaFormulaArchiveList) {
            csvWriter.writeNext(new String[]{
                    String.valueOf(kibanaFormulaArchive.getCampaignId()),
                    String.valueOf(kibanaFormulaArchive.getTotalClicks()),
                    String.valueOf(kibanaFormulaArchive.getTotalRequest()),
            });
        }

        csvWriter.flush();
        return outputStream.toByteArray();
    }

//    @Scheduled(cron = "0 26 10 * * *")
    public void sendScheduledCsvEmail() throws Exception {

        // Fetch users directly inside scheduler
        List<KibanaFormulaArchive> kibanaFormulaArchiveList = repository.findAll();

        // Generate CSV
        byte[] csvBytes =generateCsvWithOpenCsv(kibanaFormulaArchiveList);

        // Build email
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo("vigneshphp7@gmail.com");
        helper.setSubject("kibanaFormula Report - CSV Attachment");
        helper.setText("Please find the attached CSV report.", false);
        helper.addAttachment("kibana_formula_report.csv", new ByteArrayResource(csvBytes));
        mailSender.send(message);
    }


}
