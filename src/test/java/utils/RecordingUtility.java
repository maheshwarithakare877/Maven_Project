package utils;


import org.monte.media.Format;
import org.monte.media.math.Rational;
import org.monte.screenrecorder.ScreenRecorder;

import java.awt.*;
import java.io.File;

import static org.monte.media.FormatKeys.*;
import static org.monte.media.VideoFormatKeys.*;

public class RecordingUtility
{
    static ScreenRecorder recorder;

    public static void startRecording() throws Exception {
        GraphicsConfiguration gc =
                GraphicsEnvironment.getLocalGraphicsEnvironment()
                        .getDefaultScreenDevice()
                        .getDefaultConfiguration();

        Rectangle area = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
        File outDir = new File("D:\\MavenProject\\maven-project\\screenShort\\recordings");

        recorder = new ScreenRecorder(gc, area,
                new Format(MediaTypeKey, MediaType.FILE, MimeTypeKey, MIME_AVI),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        CompressorNameKey, ENCODING_AVI_TECHSMITH_SCREEN_CAPTURE,
                        DepthKey, 24, FrameRateKey, Rational.valueOf(15),
                        QualityKey, 1.0f, KeyFrameIntervalKey, 15 * 60),
                new Format(MediaTypeKey, MediaType.VIDEO, EncodingKey, "black",
                        FrameRateKey, Rational.valueOf(30)),
                null, outDir) {
            @Override protected File createMovieFile(Format f) {
                return new File(outDir, "AlertTest-" + System.currentTimeMillis() + ".avi");
            }
        };
        recorder.start();
    }

    public static void stopRecording() throws Exception
    { if (recorder != null) recorder.stop();
    }
}
