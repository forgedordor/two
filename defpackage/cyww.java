package defpackage;

import com.google.android.apps.messaging.ui.mediapicker.c2o.customization.CustomizationModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyww {
    public final CustomizationModel a;
    private final List b;
    private final crqv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: BuilderType */
    /* JADX WARN: Multi-variable type inference failed */
    public cyww(crqv crqvVar, ekgp ekgpVar) {
        this.c = crqvVar;
        CustomizationModel customizationModel = new CustomizationModel();
        this.a = customizationModel;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.addAll(ekgpVar.keySet());
        arrayList.remove(evyz.CAMERA_GALLERY);
        boolean z = ((Boolean) ccze.c.e()).booleanValue() && !ujw.b();
        boolean z2 = ((Boolean) ccze.f.e()).booleanValue() && !ujw.c();
        boolean zBooleanValue = ((Boolean) ccze.L.e()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) ccze.g.e()).booleanValue();
        if (!z) {
            arrayList.remove(evyz.GIF);
        }
        if (!z2) {
            arrayList.remove(evyz.EXPRESSIVE_STICKER);
        }
        if (zBooleanValue) {
            arrayList.remove(evyz.GALLERY);
        }
        if (zBooleanValue2) {
            arrayList.remove(evyz.EMOJI);
        }
        if (!arrayList.contains(evyz.CUSTOMIZATION)) {
            if (c()) {
                a();
            }
            b();
            return;
        }
        if (!((Boolean) ccze.b.e()).booleanValue()) {
            if (c()) {
                a();
            }
            b();
            return;
        }
        byte[] bArrR = crqvVar.r("c2o_category_order");
        if (bArrR == null) {
            b();
            return;
        }
        try {
            customizationModel.a.clear();
            customizationModel.a.addAll(((evzd) ((evyy) ((evyy) evzd.a.createBuilder()).mergeFrom(bArrR)).build()).b);
        } catch (evtj unused) {
            cqca.f("Bugle", "CategoryOrderUtil: Cannot re-create category order from preferences. Reloading default order");
            a();
            b();
        }
        if (this.a.a() == this.b.size()) {
            return;
        }
        a();
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a() {
        this.c.n("c2o_category_order");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        List list = this.b;
        int size = list.size();
        evzc[] evzcVarArr = new evzc[size];
        Arrays.fill(evzcVarArr, evzc.VISIBLE);
        int size2 = list.size();
        boolean[] zArr = new boolean[size2];
        for (int i = 0; i < list.size(); i++) {
            int iOrdinal = ((evyz) list.get(i)).ordinal();
            boolean zBooleanValue = true;
            if (iOrdinal != 1) {
                if (iOrdinal == 4 || iOrdinal == 6) {
                    zBooleanValue = false;
                } else if (iOrdinal == 7) {
                    zBooleanValue = ((Boolean) ccze.b.e()).booleanValue();
                } else if (iOrdinal == 8 && (!((Boolean) ccze.c.e()).booleanValue() || ujw.b())) {
                }
            } else if (!((Boolean) ccze.g.e()).booleanValue()) {
            }
            zArr[i] = zBooleanValue;
        }
        CustomizationModel customizationModel = this.a;
        ArrayList arrayList = customizationModel.a;
        arrayList.clear();
        cqaz.a(list.size(), size);
        cqaz.a(list.size(), size2);
        evza evzaVar = (evza) evzb.a.createBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            evyz evyzVar = (evyz) list.get(i2);
            evzaVar.copyOnWrite();
            ((evzb) evzaVar.instance).b = evyzVar.a();
            evzc evzcVar = evzcVarArr[i2];
            evzaVar.copyOnWrite();
            ((evzb) evzaVar.instance).c = evzcVar.a();
            boolean z = zArr[i2];
            evzaVar.copyOnWrite();
            ((evzb) evzaVar.instance).d = z;
            arrayList.add(evzaVar.build());
        }
        customizationModel.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean c() {
        return this.c.p("c2o_category_order");
    }
}
