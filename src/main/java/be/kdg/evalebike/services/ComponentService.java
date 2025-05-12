package be.kdg.evalebike.services;

import be.kdg.evalebike.domain.Components;
import be.kdg.evalebike.domain.Condition;
import be.kdg.evalebike.repositories.ComponentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ComponentService {
    private final ComponentRepository componentRepository;

    public ComponentService(ComponentRepository componentRepository) {
        this.componentRepository = componentRepository;
    }

    public List<Map<String, Object>> createMapOfVIComponents(Components components) {
        List<Map<String, Object>> componentStatusList = new ArrayList<>();

        componentStatusList.add(Map.of("name", "Tyres", "value", components.getTyres()));
        componentStatusList.add(Map.of("name", "Bell", "value", components.getBell()));
        componentStatusList.add(Map.of("name", "Crank", "value", components.getCrank()));
        componentStatusList.add(Map.of("name", "Electric Cabling", "value", components.getElectricCabling()));
        componentStatusList.add(Map.of("name", "Frame", "value", components.getFrame()));
        componentStatusList.add(Map.of("name", "Handles", "value", components.getHandles()));
        componentStatusList.add(Map.of("name", "Chain", "value", components.getChain()));
        componentStatusList.add(Map.of("name", "Pedals", "value", components.getPedals()));
        componentStatusList.add(Map.of("name", "Reflectors", "value", components.getReflectors()));
        componentStatusList.add(Map.of("name", "Brake Pads", "value", components.getBrakePads()));
        componentStatusList.add(Map.of("name", "Brake Handles", "value", components.getBrakeHandles()));
        componentStatusList.add(Map.of("name", "Brake Cables", "value", components.getBrakeCables()));
        componentStatusList.add(Map.of("name", "Brake Disks", "value", components.getBrakeDisks()));
        componentStatusList.add(Map.of("name", "Shift Cables", "value", components.getShiftCables()));
        componentStatusList.add(Map.of("name", "Mudguards", "value", components.getMudguards()));
        componentStatusList.add(Map.of("name", "Handlebar", "value", components.getHandlebar()));
        componentStatusList.add(Map.of("name", "Rear Gear", "value", components.getRearGear()));
        componentStatusList.add(Map.of("name", "Front Gear", "value", components.getFrontGear()));
        componentStatusList.add(Map.of("name", "Spokes", "value", components.getSpokes()));
        componentStatusList.add(Map.of("name", "Rear Suspension", "value", components.getRearSuspension()));
        componentStatusList.add(Map.of("name", "Front Suspension", "value", components.getFrontSuspension()));
        componentStatusList.add(Map.of("name", "Saddle", "value", components.getSaddle()));

        return componentStatusList;
    }

    public List<Map<String, Object>>createMapOfFPComponents (Components components) {
        List<Map<String, Object>> functionalComponentStatusList = new ArrayList<>();

        functionalComponentStatusList.add(Map.of("name", "Rear Light", "value", components.getRearLight()));
        functionalComponentStatusList.add(Map.of("name", "Rear Brake", "value", components.getRearBrake()));
        functionalComponentStatusList.add(Map.of("name", "Derailleur Gears", "value", components.getDerailleurGears()));
        functionalComponentStatusList.add(Map.of("name", "Display", "value", components.getDisplay()));
        functionalComponentStatusList.add(Map.of("name", "Phone Holder", "value", components.getPhoneHolder()));
        functionalComponentStatusList.add(Map.of("name", "Hub Gear", "value", components.getHubGear()));
        functionalComponentStatusList.add(Map.of("name", "Front light", "value", components.getFrontLight()));
        functionalComponentStatusList.add(Map.of("name", "Front Brake", "value", components.getFrontBrake()));
        functionalComponentStatusList.add(Map.of("name", "Saddle Suspension", "value", components.getSaddleSuspension()));

        return functionalComponentStatusList;
    }

    public Components add(Components components) {
        componentRepository.save(components);
        return components;
    }


}
