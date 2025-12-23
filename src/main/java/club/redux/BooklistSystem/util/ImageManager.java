package club.redux.BooklistSystem.util;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;

public class ImageManager {

    public static final String IMAGE_DIR = "src/main/resources/static/img/";

    public static final String DEFAULT_IMAGE = "/img/default.png";

    public static String update(HttpServletRequest request, String filePartName) {
        String photo = "";

        try {
            if (!(request instanceof MultipartHttpServletRequest multipartRequest)) {
                throw new Exception("请求类型错误");
            }

            MultipartFile file = multipartRequest.getFile(filePartName);
            if (file == null || file.isEmpty()) {
                throw new Exception("文件不存在");
            }

            photo = ImageManager.saveImage(file).orElseThrow(() -> new Exception("文件上传失败"));
        } catch (Exception e) {
            LogPrinter.Err.printLine(e.getMessage());
        }

        return photo;
    }

    /**
     * 保存图片至文件系统
     *
     * @param image 上传的图片
     * @return 如果保存成功，返回图片路径的Optional对象；如果保存失败，返回空的Optional对象
     */
    public static Optional<String> saveImage(MultipartFile image) {
        String imageName = UUID.randomUUID() + "." + getImageExtension(image.getOriginalFilename());
        String imagePath = IMAGE_DIR + imageName;

        try {
            Files.copy(image.getInputStream(), Paths.get(imagePath), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            return Optional.empty();
        }

        return Optional.of("/img/" + imageName);
    }

    public static Optional<byte[]> getImage(String filename) {
        try {
            return Optional.of(Files.readAllBytes(Paths.get(IMAGE_DIR + filename)));
        } catch (IOException e) {
            return Optional.empty();
        }
    }

    private static String getImageExtension(String imageName) {
        if (imageName == null || imageName.isEmpty())
            return "";

        return imageName.substring(imageName.lastIndexOf(".") + 1);
    }
}
