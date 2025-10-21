import java.util.*;
import java.util.stream.Collectors;
public interface Statistics {
    //central tendancies
    static double mean(List<? extends Number> dataset) {
        double allnums=0;
        for(Number i:dataset) {
            allnums+=i.doubleValue();
        }
        return (double)allnums/dataset.size();
    }
    static double median(List<? extends Number> dataset) {
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);

        if(mirror.size()%2==0) {
            return ((mirror.get(mirror.size()/2)+mirror.get((mirror.size()/2)-1))/2);
        } else {
            return (mirror.get((mirror.size()/2)));
        }
    }
    static double mode(List<? extends Number> dataset) {
        int currentmode;
        HashMap<Double, Integer> modemap = new HashMap<>();
        for(Number i:dataset) {
            if (modemap.containsKey(i.doubleValue())){
                currentmode=modemap.get(i.doubleValue());
                modemap.put(i.doubleValue(), currentmode+1);
            } else {
                modemap.put(i.doubleValue(), 1);
            }
        }
        return Collections.max(modemap.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
    static double modeAmount(List<? extends Number> dataset) {
        int currentmode;
        HashMap<Double, Integer> modemap = new HashMap<>();
        for(Number i:dataset) {
            if (modemap.containsKey(i.doubleValue())){
                currentmode=modemap.get(i.doubleValue());
                modemap.put(i.doubleValue(), currentmode+1);
            } else {
                modemap.put(i.doubleValue(), 0);
            }
        }
        return modemap.get(Collections.max(modemap.entrySet(), Map.Entry.comparingByValue()).getKey())+1;
    }
    static double largest(List<? extends Number> dataset) {
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);
        return mirror.getLast();
    }
    static double smallest(List<? extends Number> dataset) {
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);
        return mirror.getFirst();
    }
    static double firstQuartile(List<? extends Number> dataset) {  
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);

        if(mirror.size()%2==0) {
            return ((mirror.get(mirror.size()/4)+mirror.get((mirror.size()/4)-1))/2);
        } else {
            return (mirror.get((mirror.size()/4)));
        }
    }
    static double thirdQuartile(List<? extends Number> dataset) {  
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);

        if(mirror.size()%2==0) {
            return ((mirror.get((mirror.size()/4)*3)+mirror.get(((mirror.size()/4)*3)-1))/2);
        } else {
            return (mirror.get(((mirror.size()/4)*3)));
        }
    }
    static double percentile(List<? extends Number> dataset, double percent) {
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);
        
        if(percent>1 || percent<0) {
            return 0.0;
        } else if(percent==1) {
            return (mirror.get(mirror.size()-1));
        } else if(percent==0) {
            return (mirror.get(0));
        }
        
        if(mirror.size()%2==0) {
            return ((mirror.get((int)(((double)mirror.size())*percent))+mirror.get(((int)(((double)mirror.size())*percent))-1))/2);
        } else {
            return (mirror.get((int) (((double)mirror.size())*percent)));
        }
    }
    
    //dispersion and variability
    static double range(List<? extends Number> dataset) {
        LinkedList<Integer> mirror=new LinkedList<>();
        mirror.addAll(dataset.stream().map(Number::intValue).collect(Collectors.toCollection(LinkedList::new)));
        Collections.sort(mirror);
        return mirror.getLast()-mirror.getFirst();
    }
    static double interQuartileRange(List<? extends Number> dataset) {
        return thirdQuartile(dataset)-firstQuartile(dataset);
    }

    //others
    static HashMap<Double, Integer> getFrequencies(List<? extends Number> dataset) {
        int currentmode;
        HashMap<Double, Integer> modemap = new HashMap<>();
        for(Number i:dataset) {
            if (modemap.containsKey(i.doubleValue())){
                currentmode=modemap.get(i.doubleValue());
                modemap.put(i.doubleValue(), currentmode+1);
            } else {
                modemap.put(i.doubleValue(), 1);
            }
        }
        return modemap;
    }
}
