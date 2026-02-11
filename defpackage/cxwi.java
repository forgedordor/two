package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxwi implements TextWatcher {
    final /* synthetic */ String a;
    final /* synthetic */ EditText b;
    final /* synthetic */ cxwj c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxwi(cxwj cxwjVar, String str, EditText editText) {
        this.a = str;
        this.b = editText;
        this.c = cxwjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ekgp ekgpVar = cxwj.b;
        final String str = this.a;
        if (!ekgpVar.containsKey(str)) {
            ekrw ekrwVarJ = cxwj.a.j();
            ekrwVarJ.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/ui/debug/cloudstore/DebugCmsUtils$5", "onTextChanged", 452, "DebugCmsUtils.java")).t("DebugCmsUtils: Cannot %s using createCmsSettingsEditText", str);
        } else {
            final String strTrim = this.b.getText().toString().trim();
            Runnable runnable = new Runnable() { // from class: cxwh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0083 A[Catch: Exception -> 0x0111, TryCatch #0 {Exception -> 0x0111, blocks: (B:3:0x000e, B:6:0x001e, B:8:0x0024, B:11:0x002c, B:32:0x0065, B:63:0x00f6, B:33:0x006e, B:34:0x0079, B:35:0x007a, B:36:0x0083, B:37:0x009c, B:58:0x00d3, B:59:0x00db, B:60:0x00e6, B:61:0x00e7, B:62:0x00ef), top: B:68:0x000e }] */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x00ef A[Catch: Exception -> 0x0111, TryCatch #0 {Exception -> 0x0111, blocks: (B:3:0x000e, B:6:0x001e, B:8:0x0024, B:11:0x002c, B:32:0x0065, B:63:0x00f6, B:33:0x006e, B:34:0x0079, B:35:0x007a, B:36:0x0083, B:37:0x009c, B:58:0x00d3, B:59:0x00db, B:60:0x00e6, B:61:0x00e7, B:62:0x00ef), top: B:68:0x000e }] */
                /* JADX WARN: Type inference failed for: r7v14, types: [cmfo, java.lang.Object] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    char c;
                    char c2;
                    String str2 = str;
                    try {
                        boolean zEquals = Objects.equals(str2, "Set cmsD2DTimestamp");
                        final String str3 = strTrim;
                        cxwi cxwiVar = this.a;
                        if (zEquals || Objects.equals(str2, "Set dailyRetrievedCmsTimestamp") || Objects.equals(str2, "Set cmsOptOutTimestamp")) {
                            evvp evvpVarG = evxc.g(str3);
                            int iHashCode = str2.hashCode();
                            if (iHashCode == -1992473589) {
                                if (str2.equals("Set cmsD2DTimestamp")) {
                                    c = 0;
                                }
                                if (c == 0) {
                                }
                            } else if (iHashCode != 689017808) {
                                c = (iHashCode == 1760997274 && str2.equals("Set dailyRetrievedCmsTimestamp")) ? (char) 1 : (char) 65535;
                                if (c == 0) {
                                    cxwiVar.c.c.T(evvpVarG);
                                } else if (c == 1) {
                                    cxwiVar.c.c.V(evvpVarG);
                                } else {
                                    if (c != 2) {
                                        throw new IllegalArgumentException(a.v(str2, "Invalid title: "));
                                    }
                                    cxwiVar.c.c.U(evvpVarG);
                                }
                            } else {
                                if (str2.equals("Set cmsOptOutTimestamp")) {
                                    c = 2;
                                }
                                if (c == 0) {
                                }
                            }
                        } else {
                            int iHashCode2 = str2.hashCode();
                            if (iHashCode2 == -1195036625) {
                                if (str2.equals("Set deviceId")) {
                                    c2 = 0;
                                }
                                if (c2 == 0) {
                                }
                            } else if (iHashCode2 != 253429816) {
                                c2 = (iHashCode2 == 1946009007 && str2.equals("Set PriorToCmsGaiaId")) ? (char) 1 : (char) 65535;
                                if (c2 == 0) {
                                    aurx aurxVar = cxwiVar.c.c;
                                    ecem.b();
                                    aurxVar.e.get().m(new ejvr() { // from class: auoi
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            cqce cqceVar = aurx.a;
                                            aumg builder = ((aumq) obj).toBuilder();
                                            builder.copyOnWrite();
                                            aumq aumqVar = (aumq) builder.instance;
                                            String str4 = str3;
                                            str4.getClass();
                                            aumqVar.b |= 8;
                                            aumqVar.g = str4;
                                            return builder.build();
                                        }
                                    });
                                    aurxVar.L();
                                } else if (c2 == 1) {
                                    cxwiVar.c.c.ae(str3);
                                } else {
                                    if (c2 != 2) {
                                        throw new UnsupportedOperationException(a.v(str2, "No code to "));
                                    }
                                    cxwiVar.c.c.af(str3);
                                }
                            } else {
                                if (str2.equals("Set priorToDeviceId")) {
                                    c2 = 2;
                                }
                                if (c2 == 0) {
                                }
                            }
                        }
                        ekrw ekrwVarH = cxwj.a.h();
                        ekrwVarH.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/ui/debug/cloudstore/DebugCmsUtils$5", "onTextChanged", 493, "DebugCmsUtils.java")).D("DebugCmsUtils: Successfully %s to %s", str2, str3);
                    } catch (Exception e) {
                        ekrw ekrwVarJ2 = cxwj.a.j();
                        ekrwVarJ2.X(eksq.a, "BugleCms");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/ui/debug/cloudstore/DebugCmsUtils$5", "onTextChanged", 496, "DebugCmsUtils.java")).t("DebugCmsUtils: Failed to %s", str2);
                    }
                }
            };
            eosc eoscVar = this.c.d;
            eijx.f(runnable, eoscVar).k(auvh.b(), eoscVar);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
