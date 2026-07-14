package com.adz.adzimpression.payload.macro;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationMacro {
    private Long macroId;
    private String macroName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
