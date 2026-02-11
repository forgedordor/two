package defpackage;

import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wuw implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wuy b;
    final /* synthetic */ wun c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wuw(fdpm fdpmVar, wuy wuyVar, wun wunVar) {
        this.a = fdpmVar;
        this.b = wuyVar;
        this.c = wunVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wuv wuvVar;
        djcr djcrVar;
        if (fcxyVar instanceof wuv) {
            wuvVar = (wuv) fcxyVar;
            int i = wuvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wuvVar.b = i - Integer.MIN_VALUE;
            } else {
                wuvVar = new wuv(this, fcxyVar);
            }
        }
        Object obj2 = wuvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wuvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List<vvs> list = (List) obj;
            wuy wuyVar = this.b;
            wun wunVar = this.c;
            wpm wpmVarB = wpn.b(list, new wnn(doin.c, wuyVar.c, null));
            ekrg ekrgVar = wuy.a;
            ekrw ekrwVarE = ekrgVar.e();
            ekrz ekrzVar = eksq.a;
            ekrwVarE.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/info/DraftInfoUiAdapterImpl", "getInfoUiData", 98, "DraftInfoUiAdapterImpl.kt")).t("Info UI data calculated %s", wpmVarB);
            long j = wpmVarB.a;
            cczi ccziVar = waj.a;
            if (j <= ((Number) waj.a.e()).floatValue() * wunVar.b) {
                ekrw ekrwVarG = ekrgVar.g();
                ekrwVarG.X(ekrzVar, "BugleComposeRow2");
                ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/info/DraftInfoUiAdapterImpl", "getInfoUiData", 100, "DraftInfoUiAdapterImpl.kt")).q("Skipping info UI data");
                djcrVar = null;
            } else {
                int i3 = 0;
                int i4 = 0;
                for (vvs vvsVar : list) {
                    if (fdbq.f(vvt.b(vvsVar), doid.a)) {
                        i3++;
                    } else if (fdbq.f(vvt.b(vvsVar), doie.a)) {
                        i4++;
                    }
                }
                ekrw ekrwVarG2 = ekrgVar.g();
                ekrwVarG2.X(ekrzVar, "BugleComposeRow2");
                ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/info/DraftInfoUiAdapterImpl", "getInfoUiData", 113, "DraftInfoUiAdapterImpl.kt")).u("Info UI data imageCount: %d, videoCount: %d", i3, i4);
                String string = wuyVar.b.getString((i3 <= 0 || i4 != 0) ? (i3 != 0 || i4 <= 0) ? R.string.lower_media_quality_info_text : R.string.lower_video_quality_info_text : R.string.lower_image_quality_info_text);
                string.getClass();
                djcrVar = new djcr(string);
            }
            wuvVar.b = 1;
            if (fdpmVar.fO(djcrVar, wuvVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
