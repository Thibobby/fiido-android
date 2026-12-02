package fr.fiidoexplorer.app;

import android.app.Activity;
import android.os.Build;
import android.view.WindowManager;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

// Affiche Fiido Explorer par-dessus l'écran de verrouillage pendant un trajet (comme une app de navigation).
// Le téléphone reste verrouillé : on ne peut pas aller dans une autre app sans déverrouiller.
@CapacitorPlugin(name = "LockScreen")
public class LockScreenPlugin extends Plugin {

    @PluginMethod
    public void setShow(PluginCall call) {
        final boolean on = Boolean.TRUE.equals(call.getBoolean("on", false));
        final Activity activity = getActivity();
        activity.runOnUiThread(() -> {
            if (Build.VERSION.SDK_INT >= 27) {
                activity.setShowWhenLocked(on);
            } else if (on) {
                activity.getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
            } else {
                activity.getWindow().clearFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
            }
            JSObject result = new JSObject();
            result.put("on", on);
            call.resolve(result);
        });
    }
}
