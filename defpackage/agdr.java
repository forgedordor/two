package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.google.android.apps.messaging.ui.mediaviewer.data.MediaViewerItem;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Optional;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agdr implements afyy, afyx {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/targets/MediaViewerNavigationHandler");
    private final Context b;
    private final czmb c;
    private final agax d;
    private final Optional e;
    private final bxle f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agdr(Context context, czmb czmbVar, agax agaxVar, Optional optional, bxle bxleVar) {
        bxleVar.getClass();
        this.b = context;
        this.c = czmbVar;
        this.d = agaxVar;
        this.e = optional;
        this.f = bxleVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afyx
    public final /* bridge */ /* synthetic */ Object a(afzx afzxVar, fcxy fcxyVar) {
        return d(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b(Lafzx;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.afyy
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(agdn agdnVar, fcxy fcxyVar) throws Throwable {
        agdp agdpVar;
        boolean z;
        Uri uri;
        Uri uri2;
        List list;
        Integer num;
        if (fcxyVar instanceof agdp) {
            agdpVar = (agdp) fcxyVar;
            int i = agdpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agdpVar.c = i - Integer.MIN_VALUE;
            } else {
                agdpVar = new agdp(this, fcxyVar);
            }
        }
        agdp agdpVar2 = agdpVar;
        Object objA = agdpVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agdpVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            String str = agdnVar.b;
            if (str != null) {
                z = le.z(str);
            } else {
                Integer num2 = agdnVar.e;
                if (num2 != null) {
                    z = le.z(((MediaViewerItem) agdnVar.d.get(num2.intValue())).h());
                }
                czma czmaVarA = this.c.a(this.b);
                czmaVarA.c(agdnVar.i);
                if (str != null) {
                    czmaVarA.a(str);
                }
                uri = agdnVar.a;
                if (uri != null) {
                    czmaVarA.b(uri);
                }
                uri2 = agdnVar.c;
                if (uri2 != null) {
                    czmaVarA.a.putExtra("photos", uri2);
                }
                List list2 = agdnVar.d;
                list = true != list2.isEmpty() ? list2 : null;
                if (list != null) {
                    czmaVarA.a.putParcelableArrayListExtra("media_viewer_items", new ArrayList<>(list));
                }
                num = agdnVar.e;
                if (num != null) {
                    czmaVarA.a.putExtra("media_viewer_position", num.intValue());
                }
                Intent intent = czmaVarA.a;
                intent.putExtra("media_editor_type", 1);
                intent.putExtra("open_in_editor", false);
                intent.putExtra("video_start_ts", fdhi.g(agdnVar.f));
                intent.putExtra("start_playing_video", agdnVar.g);
                List list3 = agdnVar.h;
                Intent flags = intent.setFlags(536870912);
                flags.getClass();
                agax agaxVar = this.d;
                aeo aeoVar = new aeo();
                agdpVar2.c = 1;
                objA = agaxVar.a("com.google.android.apps.messaging.navigation.targets.MediaViewer", aeoVar, flags, null, agdpVar2);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            if (z && this.e.isEmpty()) {
                Uri uriB = agdnVar.a;
                if (uriB == null) {
                    List list4 = agdnVar.d;
                    if (!list4.isEmpty()) {
                        Integer num3 = agdnVar.e;
                        uriB = ((MediaViewerItem) list4.get(num3 != null ? num3.intValue() : 0)).b();
                    }
                }
                if (uriB == null) {
                    ((ekrd) a.j().h("com/google/android/apps/messaging/navigation/targets/MediaViewerNavigationHandler", "launchExternalVideoViewer", 235, "MediaViewer.kt")).q("Skipping launching external video player because of null uri");
                } else {
                    Context context = this.b;
                    Uri uriE = bxlf.e(context, uriB);
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.addFlags(1);
                    String scheme = uriE.getScheme();
                    String path = uriE.getPath();
                    bxle bxleVar = this.f;
                    if (fdbq.f(scheme, "file") && path != null) {
                        uriE = FileProvider.a(context, bxleVar.a, new File(path));
                    }
                    intent2.putExtra("SingleItemOnly", true);
                    intent2.setDataAndType(uriE, "video/*");
                    ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/targets/MediaViewerNavigationHandler", "launchExternalVideoViewer", 253, "MediaViewer.kt")).q("Launching external video player");
                    eiid.o(context, intent2);
                }
                return null;
            }
            czma czmaVarA2 = this.c.a(this.b);
            czmaVarA2.c(agdnVar.i);
            if (str != null) {
            }
            uri = agdnVar.a;
            if (uri != null) {
            }
            uri2 = agdnVar.c;
            if (uri2 != null) {
            }
            List list22 = agdnVar.d;
            if (true != list22.isEmpty()) {
            }
            if (list != null) {
            }
            num = agdnVar.e;
            if (num != null) {
            }
            Intent intent3 = czmaVarA2.a;
            intent3.putExtra("media_editor_type", 1);
            intent3.putExtra("open_in_editor", false);
            intent3.putExtra("video_start_ts", fdhi.g(agdnVar.f));
            intent3.putExtra("start_playing_video", agdnVar.g);
            List list32 = agdnVar.h;
            Intent flags2 = intent3.setFlags(536870912);
            flags2.getClass();
            agax agaxVar2 = this.d;
            aeo aeoVar2 = new aeo();
            agdpVar2.c = 1;
            objA = agaxVar2.a("com.google.android.apps.messaging.navigation.targets.MediaViewer", aeoVar2, flags2, null, agdpVar2);
            if (objA == fcylVar) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        adh adhVar = (adh) objA;
        ((ekrd) a.f().h("com/google/android/apps/messaging/navigation/targets/MediaViewerNavigationHandler", "navigate", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "MediaViewer.kt")).t("MediaViewer activity result: %s", adhVar);
        return agdo.a(adhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        agdq agdqVar;
        if (fcxyVar instanceof agdq) {
            agdqVar = (agdq) fcxyVar;
            int i = agdqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agdqVar.c = i - Integer.MIN_VALUE;
            } else {
                agdqVar = new agdq(this, fcxyVar);
            }
        }
        Object objB = agdqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agdqVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            agax agaxVar = this.d;
            aeo aeoVar = new aeo();
            agdqVar.c = 1;
            objB = agaxVar.b("com.google.android.apps.messaging.navigation.targets.MediaViewer", aeoVar, agdqVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        adh adhVar = (adh) objB;
        ((ekrd) a.f().h("com/google/android/apps/messaging/navigation/targets/MediaViewerNavigationHandler", "resumeNavigation", 213, "MediaViewer.kt")).t("MediaViewer activity result: %s", adhVar);
        return agdo.a(adhVar);
    }
}
