package com.adz.adzimpression.service.kibanatotalbiddata;

import com.adz.adzimpression.model.KibanaTotalBidData;
import com.adz.adzimpression.payload.kibanatotalbiddata.ApiResponseKibanaTotalBidData;
import com.adz.adzimpression.payload.kibanatotalbiddata.InformationKibanaTotalBidData;
import com.adz.adzimpression.payload.kibanatotalbiddata.KibanaTotalBidDataData;
import com.adz.adzimpression.repository.KibanaTotalBidDataRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KibanaTotalBidDataServiceImpl implements KibanaTotalBidDataService {

    private final KibanaTotalBidDataRepository kibanaTotalBidDataRepository;
    private final ModelMapper modelMapper;

    @Override
    @Cacheable(
            value = "KibanaTotalBidData",
            key = "'all'"
    )
    public ApiResponseKibanaTotalBidData getAllKibanaTotalBidData() {

        List<InformationKibanaTotalBidData> informationKibanaTotalBidData = kibanaTotalBidDataRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationKibanaTotalBidData,"KibanaTotalBidData fetched successfully");
    }

    private InformationKibanaTotalBidData mapToInfo(KibanaTotalBidData kibanaTotalBidData)
    {
        return modelMapper.map(kibanaTotalBidData, InformationKibanaTotalBidData.class);
    }

    private ApiResponseKibanaTotalBidData buildResponse(int status,List<InformationKibanaTotalBidData> data,String message)
    {
        return new ApiResponseKibanaTotalBidData(status,new KibanaTotalBidDataData(data==null?Collections.emptyList():data),message);
    }

}
