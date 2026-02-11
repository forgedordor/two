package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.View;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.setupcompat.internal.TemplateLayout;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efuo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(Context context) {
        char c;
        String strJ = efsj.h(context).j(context, efsh.CONFIG_LAYOUT_GRAVITY);
        if (strJ == null) {
            return 0;
        }
        String lowerCase = strJ.toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1364013995) {
            c = (iHashCode == 109757538 && lowerCase.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) ? (char) 1 : (char) 65535;
        } else if (lowerCase.equals("center")) {
            c = 0;
        }
        if (c != 0) {
            return c != 1 ? 0 : 8388611;
        }
        return 17;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TemplateLayout b(Activity activity) {
        View viewFindViewById;
        if (activity == null || (viewFindViewById = activity.findViewById(R.id.suc_layout_status)) == null) {
            return null;
        }
        return (TemplateLayout) viewFindViewById.getParent();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(View view) {
        Activity activityE;
        if (view instanceof efrl) {
            return ((efrl) view).e();
        }
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT < 29 || !efsj.h(context).m()) {
            return false;
        }
        try {
            efte efteVar = efrl.a;
            activityE = efsj.e(context);
            if (activityE != null) {
                try {
                    TemplateLayout templateLayoutB = b(activityE);
                    if (templateLayoutB instanceof efrl) {
                        return ((efrl) templateLayoutB).e();
                    }
                } catch (ClassCastException | IllegalArgumentException unused) {
                }
            }
        } catch (ClassCastException | IllegalArgumentException unused2) {
            activityE = null;
        }
        boolean zA = activityE != null ? eftj.a(activityE.getIntent()) : false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.sucUsePartnerResource});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        return zA || z;
    }
}
