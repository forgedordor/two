package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ager extends fcyz implements fdat {
    int a;
    final /* synthetic */ ages b;
    final /* synthetic */ ageo c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ager(fcxy fcxyVar, ages agesVar, ageo ageoVar) {
        super(2, fcxyVar);
        this.b = agesVar;
        this.c = ageoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ager) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Uri uriFromFile;
        Uri uri;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        if (i2 == 0) {
            fctl.b(obj);
            try {
                File file = new File(this.b.b.getCacheDir(), "profile_photo");
                if (!file.exists()) {
                    file.mkdir();
                }
                File fileCreateTempFile = File.createTempFile("ProfilePhoto-", "-cropped.jpeg", file);
                fileCreateTempFile.getClass();
                uriFromFile = Uri.fromFile(fileCreateTempFile);
            } catch (IOException e) {
                ekrw ekrwVarI = ages.a.i();
                ekrwVarI.X(eksq.a, "BugleProfilePhotoPicker");
                ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/navigation/targets/ProfilePhotoPickerNavigationHandler", "generateTempCroppedImageUri", 102, "ProfilePhotoPicker.kt")).t("Unable to generate temp URI for Obake: ", e.getMessage());
                uriFromFile = null;
            }
            if (uriFromFile == null) {
                return null;
            }
            ages agesVar = this.b;
            ListenableFuture listenableFutureB = agesVar.e.b(agesVar.d);
            this.d = uriFromFile;
            this.a = 1;
            obj = fdxs.c(listenableFutureB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                uri = (Uri) this.d;
                fctl.b(obj);
                i = ((adh) obj).a;
                if (i != -1) {
                    return uri;
                }
                if (i == 0) {
                    ekrw ekrwVarH = ages.a.h();
                    ekrwVarH.X(eksq.a, "BugleProfilePhotoPicker");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/navigation/targets/ProfilePhotoPickerNavigationHandler$navigate$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 83, "ProfilePhotoPicker.kt")).q("Launching Obake activity canceled...");
                    return null;
                }
                ekrw ekrwVarI2 = ages.a.i();
                ekrwVarI2.X(eksq.a, "BugleProfilePhotoPicker");
                ((ekrd) ekrwVarI2.h("com/google/android/apps/messaging/navigation/targets/ProfilePhotoPickerNavigationHandler$navigate$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 86, "ProfilePhotoPicker.kt")).q("Launching Obake activity failed...");
                return null;
            }
            uriFromFile = (Uri) this.d;
            fctl.b(obj);
            ages agesVar2 = this.b;
            ageo ageoVar = this.c;
            aeo aeoVar = new aeo();
            this.d = uriFromFile;
            this.a = 3;
            obj = agesVar2.c.a(ageoVar.a, aeoVar, (Intent) obj, null, this);
            if (obj != fcylVar) {
                uri = uriFromFile;
                i = ((adh) obj).a;
                if (i != -1) {
                }
            }
            return fcylVar;
        }
        uriFromFile = (Uri) this.d;
        fctl.b(obj);
        this.d = uriFromFile;
        this.a = 2;
        obj = this.b.a(uriFromFile, (String) obj, this);
        if (obj != fcylVar) {
            ages agesVar22 = this.b;
            ageo ageoVar2 = this.c;
            aeo aeoVar2 = new aeo();
            this.d = uriFromFile;
            this.a = 3;
            obj = agesVar22.c.a(ageoVar2.a, aeoVar2, (Intent) obj, null, this);
            if (obj != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ager agerVar = new ager(fcxyVar, this.b, this.c);
        agerVar.d = obj;
        return agerVar;
    }
}
