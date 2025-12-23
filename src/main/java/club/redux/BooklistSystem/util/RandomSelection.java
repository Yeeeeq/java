package club.redux.BooklistSystem.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomSelection {
    public static <T> List<T> getRandomElements(List<T> rawSourceList, int count, boolean isRepeat) {
        if (rawSourceList == null || rawSourceList.isEmpty() || count <= 0) {
            LogPrinter.Err.printLine("随机选择错误", "原始列表为空或者选择数量小于等于0");
            return new ArrayList<>();
        }

        if (count > rawSourceList.size()) {
            count = rawSourceList.size();
        }

        List<T> source = new ArrayList<>(rawSourceList);
        List<T> result = new ArrayList<>();
        Random random = new Random();

        while (result.size() < count) {
            int index = random.nextInt(source.size());
            result.add(source.get(index));
            if (!isRepeat) {
                source.remove(index);
            }
        }

        return result;
    }
}