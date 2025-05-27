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

    public List<Map<String, String>> createMapOfVIComponents(Components components) {
        List<Map<String, String>> componentStatusList = new ArrayList<>();

        componentStatusList.add(Map.of("name", "Tyres", "value", components.getTyres().toString()));
        componentStatusList.add(Map.of("name", "Bell", "value", components.getBell().toString()));
        componentStatusList.add(Map.of("name", "Crank", "value", components.getCrank().toString()));
        componentStatusList.add(Map.of("name", "Electric Cabling", "value", components.getElectricCabling().toString()));
        componentStatusList.add(Map.of("name", "Frame", "value", components.getFrame().toString()));
        componentStatusList.add(Map.of("name", "Handles", "value", components.getHandles().toString()));
        componentStatusList.add(Map.of("name", "Chain", "value", components.getChain().toString()));
        componentStatusList.add(Map.of("name", "Pedals", "value", components.getPedals().toString()));
        componentStatusList.add(Map.of("name", "Reflectors", "value", components.getReflectors().toString()));
        componentStatusList.add(Map.of("name", "Brake Pads", "value", components.getBrakePads().toString()));
        componentStatusList.add(Map.of("name", "Brake Handles", "value", components.getBrakeHandles().toString()));
        componentStatusList.add(Map.of("name", "Brake Cables", "value", components.getBrakeCables().toString()));
        componentStatusList.add(Map.of("name", "Brake Disks", "value", components.getBrakeDisks().toString()));
        componentStatusList.add(Map.of("name", "Shift Cables", "value", components.getShiftCables().toString()));
        componentStatusList.add(Map.of("name", "Mudguards", "value", components.getMudguards().toString()));
        componentStatusList.add(Map.of("name", "Handlebar", "value", components.getHandlebar().toString()));
        componentStatusList.add(Map.of("name", "Rear Gear", "value", components.getRearGear().toString()));
        componentStatusList.add(Map.of("name", "Front Gear", "value", components.getFrontGear().toString()));
        componentStatusList.add(Map.of("name", "Spokes", "value", components.getSpokes().toString()));
        componentStatusList.add(Map.of("name", "Rear Suspension", "value", components.getRearSuspension().toString()));
        componentStatusList.add(Map.of("name", "Front Suspension", "value", components.getFrontSuspension().toString()));
        componentStatusList.add(Map.of("name", "Saddle", "value", components.getSaddle().toString()));

        return componentStatusList;
    }

    public List<Map<String, String>>createMapOfFPComponents (Components components) {
        List<Map<String, String>> functionalComponentStatusList = new ArrayList<>();

        functionalComponentStatusList.add(Map.of("name", "Rear Light", "value", components.getRearLight().toString()));
        functionalComponentStatusList.add(Map.of("name", "Rear Brake", "value", components.getRearBrake().toString()));
        functionalComponentStatusList.add(Map.of("name", "Derailleur Gears", "value", components.getDerailleurGears().toString()));
        functionalComponentStatusList.add(Map.of("name", "Display", "value", components.getDisplay().toString()));
        functionalComponentStatusList.add(Map.of("name", "Phone Holder", "value", components.getPhoneHolder().toString()));
        functionalComponentStatusList.add(Map.of("name", "Hub Gear", "value", components.getHubGear().toString()));
        functionalComponentStatusList.add(Map.of("name", "Front light", "value", components.getFrontLight().toString()));
        functionalComponentStatusList.add(Map.of("name", "Front Brake", "value", components.getFrontBrake().toString()));
        functionalComponentStatusList.add(Map.of("name", "Saddle Suspension", "value", components.getSaddleSuspension().toString()));

        return functionalComponentStatusList;
    }

    public Components add(Components components) {
        componentRepository.save(components);
        return components;
    }


}
