package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService {

    private List<Train> trainList;

    public TrainService() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper()
                .setPropertyNamingStrategy(PropertyNamingStrategy.SNAKE_CASE);
        final String TRAINS_PATH = "app/src/main/java/org/example/localDb/trains.json";
        File trains = new File(TRAINS_PATH);

        if (!trains.isFile()) {
            trains = new File("src/main/java/org/example/localDb/trains.json");
        }
        trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>() {});
    }

    public List<Train> searchTrains(String source, String destination){
        return trainList.stream().filter(train -> validTrain(train, source, destination))
                .collect(Collectors.toList());
    }

    private boolean validTrain(Train train,String source,String destination){
        List<String> stations = train.getStations();

        int sourceIdx = stations.indexOf(source.toLowerCase());
        int destIdx = stations.indexOf(destination.toLowerCase());

        return sourceIdx != -1 && destIdx != -1 && sourceIdx < destIdx;
    }
}
