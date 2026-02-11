package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.mediaviewer.MediaViewerAddMoreButtonEvent;
import com.google.android.apps.messaging.ui.mediaviewer.MediaViewerButton;
import com.google.android.apps.messaging.ui.mediaviewer.MediaViewerPrimaryButtonEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agcq implements afyy, afyx {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/targets/DirectSendViewerNavigationHandler");
    private final Context b;
    private final czmb c;
    private final agax d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agcq(Context context, czmb czmbVar, agax agaxVar) {
        this.b = context;
        this.c = czmbVar;
        this.d = agaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afyx
    public final /* bridge */ /* synthetic */ Object a(afzx afzxVar, fcxy fcxyVar) {
        return d(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b(Lafzx;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.afyy
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(agcn agcnVar, fcxy fcxyVar) throws Throwable {
        agco agcoVar;
        MediaViewerButton mediaViewerButtonA;
        if (fcxyVar instanceof agco) {
            agcoVar = (agco) fcxyVar;
            int i = agcoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agcoVar.c = i - Integer.MIN_VALUE;
            } else {
                agcoVar = new agco(this, fcxyVar);
            }
        }
        agco agcoVar2 = agcoVar;
        Object objA = agcoVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agcoVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            czmb czmbVar = this.c;
            Context context = this.b;
            int i3 = agcnVar.e;
            boolean z = i3 != 1;
            czma czmaVarA = czmbVar.a(context);
            if (i3 == 1) {
                boolean z2 = agcnVar.d;
                czmj czmjVarE = MediaViewerButton.e();
                czmjVarE.e(R.string.camera_send_media);
                czmjVarE.d(true != z2 ? R.drawable.quantum_gm_ic_send_vd_theme_24 : R.drawable.ic_e2ee_send_icon);
                czmjVarE.b(true != z2 ? R.string.camera_send_media_description : R.string.camera_send_encrypted_media_description);
                czmjVarE.c(new MediaViewerPrimaryButtonEvent());
                mediaViewerButtonA = czmjVarE.a();
            } else {
                czmj czmjVarE2 = MediaViewerButton.e();
                czmjVarE2.e(R.string.camera_attach_media);
                czmjVarE2.b(R.string.camera_attach_media_to_draft_description);
                czmjVarE2.d(R.drawable.quantum_ic_check_vd_theme_24);
                czmjVarE2.c(new MediaViewerAddMoreButtonEvent());
                mediaViewerButtonA = czmjVarE2.a();
            }
            czmj czmjVarE3 = MediaViewerButton.e();
            czmjVarE3.e(R.string.camera_add_more_media);
            czmjVarE3.b(R.string.camera_add_more_media_description);
            czmjVarE3.d(R.drawable.quantum_gm_ic_add_photo_alternate_vd_theme_24);
            czmjVarE3.c(new MediaViewerAddMoreButtonEvent());
            List listB = fcva.b(czmjVarE3.a());
            czmaVarA.c(7);
            czmaVarA.a(agcnVar.b);
            czmaVarA.b(agcnVar.a);
            Intent intent = czmaVarA.a;
            intent.putExtra("show_direct_send_viewer", true);
            intent.putExtra("show_direct_send_button", !z);
            intent.putExtra("primary_button", mediaViewerButtonA);
            intent.putParcelableArrayListExtra("secondary_button_list", new ArrayList<>(listB));
            intent.putExtra("text_caption", agcnVar.c);
            intent.putExtra("use_encrypted_icon", agcnVar.d);
            Intent flags = intent.setFlags(536870912);
            flags.getClass();
            agax agaxVar = this.d;
            aeo aeoVar = new aeo();
            agcoVar2.c = 1;
            objA = agaxVar.a("com.google.android.apps.messaging.navigation.targets.DirectSendViewer", aeoVar, flags, null, agcoVar2);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        adh adhVar = (adh) objA;
        ekrg ekrgVar = a;
        ((ekrd) ekrgVar.f().h("com/google/android/apps/messaging/navigation/targets/DirectSendViewerNavigationHandler", "navigate", 129, "DirectSendViewer.kt")).t("MediaViewer activity result: %s", adhVar);
        int i4 = adhVar.a;
        if (i4 != -1) {
            ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/navigation/targets/DirectSendViewerNavigationHandler", "navigate", 134, "DirectSendViewer.kt")).r("Skipping MediaViewer activity result because of resultCode %s", i4);
            return null;
        }
        Intent intent2 = adhVar.b;
        if (intent2 != null) {
            return agcm.a(intent2);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        agcp agcpVar;
        if (fcxyVar instanceof agcp) {
            agcpVar = (agcp) fcxyVar;
            int i = agcpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agcpVar.c = i - Integer.MIN_VALUE;
            } else {
                agcpVar = new agcp(this, fcxyVar);
            }
        }
        Object objB = agcpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agcpVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            agax agaxVar = this.d;
            aeo aeoVar = new aeo();
            agcpVar.c = 1;
            objB = agaxVar.b("com.google.android.apps.messaging.navigation.targets.DirectSendViewer", aeoVar, agcpVar);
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
        ekrg ekrgVar = a;
        ((ekrd) ekrgVar.f().h("com/google/android/apps/messaging/navigation/targets/DirectSendViewerNavigationHandler", "resumeNavigation", 151, "DirectSendViewer.kt")).t("MediaViewer activity result: %s", adhVar);
        int i3 = adhVar.a;
        if (i3 != -1) {
            ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/navigation/targets/DirectSendViewerNavigationHandler", "resumeNavigation", 156, "DirectSendViewer.kt")).r("Skipping MediaViewer activity result because of resultCode %s", i3);
            return null;
        }
        Intent intent = adhVar.b;
        if (intent != null) {
            return agcm.a(intent);
        }
        return null;
    }
}
