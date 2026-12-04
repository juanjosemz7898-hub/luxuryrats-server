package luxury.rats;

import android.app.Application;
import java.io.PrintWriter;
import java.io.StringWriter;

public class App extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        final Thread.UncaughtExceptionHandler def = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> {
            try {
                StringWriter sw = new StringWriter();
                e.printStackTrace(new PrintWriter(sw));
                String base = getString(R.string.server_url).replaceAll("/$", "");
                okhttp3.RequestBody rb = okhttp3.RequestBody.create(
                        sw.toString(), okhttp3.MediaType.parse("text/plain"));
                okhttp3.Request req = new okhttp3.Request.Builder()
                        .url(base + "/crash").post(rb).build();
                new okhttp3.OkHttpClient().newCall(req).execute();
            } catch (Exception ignored) {}
            if (def != null) def.uncaughtException(t, e);
        });
    }
}
