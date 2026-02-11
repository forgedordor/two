package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kyd {
    public Context a;
    public String b;
    public Intent[] c;
    public ComponentName d;
    public CharSequence e;
    public CharSequence f;
    public CharSequence g;
    public IconCompat h;
    public kxa[] i;
    public Set j;
    public kxx k;
    public boolean l;
    public int m;
    public PersistableBundle n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static List a(Context context, List list) {
        kxa[] kxaVarArr;
        String string;
        kxx kxxVar;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortcutInfo shortcutInfoM = kyg$$ExternalSyntheticApiModelOutline0.m(it.next());
            kyd kydVar = new kyd();
            kydVar.a = context;
            kydVar.b = shortcutInfoM.getId();
            shortcutInfoM.getPackage();
            Intent[] intents = shortcutInfoM.getIntents();
            kydVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
            kydVar.d = shortcutInfoM.getActivity();
            kydVar.e = shortcutInfoM.getShortLabel();
            kydVar.f = shortcutInfoM.getLongLabel();
            kydVar.g = shortcutInfoM.getDisabledMessage();
            if (Build.VERSION.SDK_INT >= 28) {
                shortcutInfoM.getDisabledReason();
            } else {
                shortcutInfoM.isEnabled();
            }
            kydVar.j = shortcutInfoM.getCategories();
            PersistableBundle extras = shortcutInfoM.getExtras();
            if (extras == null || !extras.containsKey("extraPersonCount")) {
                kxaVarArr = null;
            } else {
                int i = extras.getInt("extraPersonCount");
                kxaVarArr = new kxa[i];
                int i2 = 0;
                while (i2 < i) {
                    StringBuilder sb = new StringBuilder("extraPerson_");
                    int i3 = i2 + 1;
                    sb.append(i3);
                    PersistableBundle persistableBundle = extras.getPersistableBundle(sb.toString());
                    kwz kwzVar = new kwz();
                    kwzVar.a = persistableBundle.getString("name");
                    kwzVar.c = persistableBundle.getString(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
                    kwzVar.d = persistableBundle.getString("key");
                    kwzVar.e = persistableBundle.getBoolean("isBot");
                    kwzVar.f = persistableBundle.getBoolean("isImportant");
                    kxaVarArr[i2] = new kxa(kwzVar);
                    i2 = i3;
                }
            }
            kydVar.i = kxaVarArr;
            shortcutInfoM.getUserHandle();
            shortcutInfoM.getLastChangedTimestamp();
            if (Build.VERSION.SDK_INT >= 30) {
                shortcutInfoM.isCached();
            }
            shortcutInfoM.isDynamic();
            shortcutInfoM.isPinned();
            shortcutInfoM.isDeclaredInManifest();
            shortcutInfoM.isImmutable();
            shortcutInfoM.isEnabled();
            shortcutInfoM.hasKeyFieldsOnly();
            if (Build.VERSION.SDK_INT >= 29) {
                kxxVar = shortcutInfoM.getLocusId() == null ? null : kxx.a(shortcutInfoM.getLocusId());
            } else {
                PersistableBundle extras2 = shortcutInfoM.getExtras();
                if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                    kxxVar = new kxx(string);
                }
            }
            kydVar.k = kxxVar;
            kydVar.m = shortcutInfoM.getRank();
            kydVar.n = shortcutInfoM.getExtras();
            kyc.a(kydVar, null, null);
            arrayList.add(kydVar);
        }
        return arrayList;
    }
}
