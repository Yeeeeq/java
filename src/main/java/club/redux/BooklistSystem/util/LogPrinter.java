package club.redux.BooklistSystem.util;

/**
 * <p>在本项目中用于输出日志的类</p>
 */
public class LogPrinter {
    public enum MESSAGE_TYPE {
        INFO,
        WARNING,
        ERROR
    }

    /**
     * <p>获取日志前缀</p>
     *
     * @param messageType 日志类型
     * @return 日志前缀，比如"[INFO]"
     */
    public static String getPrefix(MESSAGE_TYPE messageType) {
        String pre = ">>>";
        String type = switch (messageType) {
            case INFO -> "[INFO]";
            case WARNING -> "[WARNING]";
            case ERROR -> "[ERROR]";
            default -> "[UNKNOWN]";
        };
        return pre + type;
    }

    /**
     * <p>获取日志标题</p>
     *
     * @param title 标题
     * @return 日志标题，比如"[TITLE]"
     */
    public static String getTitle(String title) {
        return "[" + title + "]";
    }

    /**
     * <p>普通日志</p>
     */
    public static class Err {
        /**
         * <p>输出一行日志</p>
         *
         * @param message 日志内容
         */
        public static void printLine(String message) {
            System.err.println(getPrefix(MESSAGE_TYPE.ERROR) + message);
        }

        /**
         * <p>输出一行日志</p>
         *
         * @param title   日志标题
         * @param message 日志内容
         */
        public static void printLine(String title, String message) {
            System.err.println(getPrefix(MESSAGE_TYPE.ERROR) + getTitle(title) + " " + message);
        }
    }

    /**
     * <p>错误日志</p>
     */
    public static class Out {
        /**
         * <p>输出一行日志</p>
         *
         * @param message 日志内容
         */
        public static void printLine(String message) {
            System.out.println(getPrefix(MESSAGE_TYPE.INFO) + message);
        }

        /**
         * <p>输出一行日志</p>
         *
         * @param title   日志标题
         * @param message 日志内容
         */
        public static void printLine(String title, String message) {
            System.out.println(getPrefix(MESSAGE_TYPE.INFO) + getTitle(title) + " " + message);
        }
    }
}
