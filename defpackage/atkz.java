package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atkz implements atjz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl");
    private final fdjx b;
    private final fcyh c;
    private final cokd d;
    private final atna e;
    private final aqzv f;
    private final aqza g;
    private final aqzj h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atkz(fdjx fdjxVar, fcyh fcyhVar, fdjx fdjxVar2, cokd cokdVar, atna atnaVar, aqzv aqzvVar, aqza aqzaVar, aqzj aqzjVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjxVar2.getClass();
        cokdVar.getClass();
        aqzvVar.getClass();
        this.b = fdjxVar;
        this.c = fcyhVar;
        this.d = cokdVar;
        this.e = atnaVar;
        this.f = aqzvVar;
        this.g = aqzaVar;
        this.h = aqzjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean y() {
        return this.f.a() || this.g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final atjx a(atir atirVar) {
        atirVar.getClass();
        String str = atirVar.a;
        if (str != null) {
            Optional optionalF = this.d.f(str, Optional.of(comc.UPLOAD));
            if (!optionalF.isPresent()) {
                atbp atbpVarG = atbq.g();
                atbpVarG.f(coid.FILE_TRANSFER_FAILURE_REASON_FAILED_TO_READ_THUMBNAIL_INFO_IN_DB);
                return new atju(atbpVarG.a());
            }
            aucj aucjVarM = ((cokk) optionalF.get()).m();
            if (aucjVarM != null && !aucjVarM.equals(aucj.a)) {
                return new atjt(aucjVarM);
            }
            atbp atbpVarG2 = atbq.g();
            atbpVarG2.f(coid.FILE_TRANSFER_FAILURE_REASON_MISSING_THUMBNAIL);
            return new atju(atbpVarG2.a());
        }
        athh athhVar = atirVar.b;
        if (athhVar == null) {
            throw new IllegalStateException("Processing id and upload id are null in getThumbnailInformation.");
        }
        atlg atlgVarB = atkj.b(atkj.a(athhVar), atmy.b);
        if (atlgVarB == null) {
            coid coidVar = ((eoth) ((aqww) this.h).a.b()).a("bugle.dont_fail_upload_resume_if_thumbnail_db_entry_is_missing") ? coid.FILE_TRANSFER_FAILURE_REASON_MISSING_THUMBNAIL : coid.FILE_TRANSFER_FAILURE_REASON_FAILED_TO_READ_THUMBNAIL_INFO_IN_DB;
            atbp atbpVarG3 = atbq.g();
            atbpVarG3.f(coidVar);
            return new atju(atbpVarG3.a());
        }
        if (atlgVarB.l() == null) {
            atbp atbpVarG4 = atbq.g();
            atbpVarG4.f(coid.FILE_TRANSFER_FAILURE_REASON_MISSING_THUMBNAIL);
            return new atju(atbpVarG4.a());
        }
        aucj aucjVarL = atlgVarB.l();
        aucjVarL.getClass();
        return new atjt(aucjVarL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final aucl b(athh athhVar) {
        List listA = atkj.a(athhVar);
        if (listA.isEmpty()) {
            return null;
        }
        atlg atlgVarB = atkj.b(listA, atmy.a);
        aucj aucjVarL = atlgVarB != null ? atlgVarB.l() : null;
        if (aucjVarL == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "getHttpRequestResult", 114, "FileProcessingDatabaseOperationsImpl.kt")).q("No file information found in database.");
            return null;
        }
        auck auckVar = (auck) aucl.a.createBuilder();
        auckVar.getClass();
        auckVar.copyOnWrite();
        aucl auclVar = (aucl) auckVar.instance;
        auclVar.c = aucjVarL;
        auclVar.b |= 1;
        evsn evsnVarBuild = auckVar.build();
        evsnVarBuild.getClass();
        aucl auclVar2 = (aucl) evsnVarBuild;
        atlg atlgVarB2 = atkj.b(listA, atmy.b);
        aucj aucjVarL2 = atlgVarB2 != null ? atlgVarB2.l() : null;
        if (aucjVarL2 != null) {
            auck auckVar2 = (auck) auclVar2.toBuilder();
            auckVar2.copyOnWrite();
            aucl auclVar3 = (aucl) auckVar2.instance;
            auclVar3.d = aucjVarL2;
            auclVar3.b |= 2;
            evsn evsnVarBuild2 = auckVar2.build();
            evsnVarBuild2.getClass();
            auclVar2 = (aucl) evsnVarBuild2;
        }
        if (this.e.a(auclVar2)) {
            return auclVar2;
        }
        ekrw ekrwVarJ2 = a.j();
        ekrwVarJ2.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
        ekrdVar2.X(coie.j, athhVar);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "getHttpRequestResult", 131, "FileProcessingDatabaseOperationsImpl.kt")).q("File upload response in database is invalid.");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final aucl c(MessageIdType messageIdType) {
        messageIdType.getClass();
        Optional optionalG = this.d.g(messageIdType);
        optionalG.getClass();
        return (aucl) fdct.b(optionalG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final cbtf d(athh athhVar) {
        return atkj.c(athhVar, atmy.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final cbtf e(athh athhVar) {
        return atkj.c(athhVar, atmy.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final eyfn f(athh athhVar) {
        return atkj.d(athhVar, atmy.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final eyfn g(athh athhVar) {
        return atkj.d(athhVar, atmy.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object h(athh athhVar, boolean z, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atkm(athhVar, z, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atjz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(athh athhVar, fcxy fcxyVar) throws Throwable {
        atko atkoVar;
        if (fcxyVar instanceof atko) {
            atkoVar = (atko) fcxyVar;
            int i = atkoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atkoVar.c = i - Integer.MIN_VALUE;
            } else {
                atkoVar = new atko(this, fcxyVar);
            }
        }
        Object objA = atkoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atkoVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b.hE());
            atkn atknVar = new atkn(null, athhVar);
            atkoVar.d = athhVar;
            atkoVar.c = 1;
            objA = fdin.a(fcyhVarA, atknVar, atkoVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = atkoVar.d;
            fctl.b(objA);
        }
        ekgb ekgbVar = (ekgb) objA;
        if (ekgbVar.size() == 0) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "deleteProcessingPipelineArtifacts", 420, "FileProcessingDatabaseOperationsImpl.kt")).q("No file processing table entries to delete or failure encoutered.");
            return fctx.a;
        }
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar2 = (ekrd) ekrwVarE2;
        ekrdVar2.X(coie.j, athhVar);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "deleteProcessingPipelineArtifacts", 426, "FileProcessingDatabaseOperationsImpl.kt")).r("Deleted %d file processing table entries.", ekgbVar.size());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object j(athh athhVar, fcxy fcxyVar) {
        String strO;
        atlg atlgVarB = atkj.b(atkj.a(athhVar), atmy.a);
        if (atlgVarB == null || (strO = atlgVarB.o()) == null) {
            return null;
        }
        return new atjy(new atis(strO), atlgVarB.d(), atlgVarB.k());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object k(athh athhVar, Uri uri, aubx aubxVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atkr(uri, aubxVar, athhVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object l(athh athhVar, cbtf cbtfVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atkt(this, athhVar, cbtfVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object m(athh athhVar, eyfn eyfnVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atks(this, athhVar, eyfnVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object n(athh athhVar, aucl auclVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atku(auclVar, this, athhVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object o(athh athhVar, Uri uri, aubx aubxVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atkw(uri, aubxVar, athhVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object p(athh athhVar, cbtf cbtfVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atky(this, athhVar, cbtfVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final Object q(athh athhVar, eyfn eyfnVar, fcxy fcxyVar) {
        Object objA = fdin.a(this.c, new atkx(this, athhVar, eyfnVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final boolean r(MessageIdType messageIdType) {
        messageIdType.getClass();
        return this.d.k(messageIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atjz
    public final boolean s(athh athhVar) {
        atlg atlgVarB = atkj.b(atkj.a(athhVar), atmy.a);
        return atlgVarB != null && atlgVarB.l() == null;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.atjz
    public final boolean t(atir atirVar, aucj aucjVar) throws IOException {
        atirVar.getClass();
        aucjVar.getClass();
        final String str = atirVar.a;
        if (str == null) {
            eieu eieuVarH = eiiy.h("FileProcessingDatabaseOperations#updateFileTransferEntryWithThumbnailInformation");
            try {
                athh athhVar = atirVar.b;
                if (athhVar == null) {
                    throw new IllegalStateException("Processing id and upload id are null in updateFileTransferEntryWithThumbnailInformation.");
                }
                boolean zX = x(athhVar, aucjVar, atmy.b);
                fczl.a(eieuVarH, null);
                return zX;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(eieuVarH, th);
                    throw th2;
                }
            }
        }
        eieu eieuVarK = eiiy.k("FileTransferDatabaseOperations#updateFileTransferEntryWithThumbnailInformation");
        try {
            String[] strArr = comb.a;
            coly colyVar = new coly();
            colyVar.ap("updateFileTransferEntryWithThumbnailInformation");
            colyVar.f(new Function() { // from class: cojl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    coma comaVar = (coma) obj;
                    eksp ekspVar = cokd.a;
                    comaVar.c(str);
                    return comaVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            colyVar.d(aucjVar);
            boolean z = colyVar.b().e() == 1;
            eieuVarK.close();
            return z;
        } catch (Throwable th3) {
            try {
                eieuVarK.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (r1.a().p(new defpackage.atkb(r9)) != false) goto L15;
     */
    @Override // defpackage.atjz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(final atir atirVar, atis atisVar) throws IOException {
        String str = atirVar.a;
        if (str != null) {
            return this.d.l(str, comc.UPLOAD, (String) atisVar.b);
        }
        eieu eieuVarH = eiiy.h("FileProcessingDatabaseOperations#updateFileTransferEntryWithTransferHandle");
        try {
            if (y()) {
                String[] strArr = atmx.a;
                atmu atmuVar = new atmu();
                atmuVar.ap("updateFileTransferEntryWithTransferHandle");
                atmuVar.g((String) atisVar.b);
                atmuVar.i(new Function() { // from class: atka
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        atmw atmwVar = (atmw) obj;
                        atmwVar.c(atirVar.b);
                        atmwVar.b(atmy.a);
                        return atmwVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                if (atmuVar.b().e() > 0) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleFileTransfer");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithTransferHandle", 308, "FileProcessingDatabaseOperationsImpl.kt")).q("Updated file processing table entry with transfer handle.");
                    fczl.a(eieuVarH, null);
                    return true;
                }
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithTransferHandle", 311, "FileProcessingDatabaseOperationsImpl.kt")).q("Failed to update file processing table entry with transfer handle.");
                fczl.a(eieuVarH, null);
                return false;
            }
            String[] strArr2 = atmx.a;
            atlj atljVar = new atlj();
            atljVar.e(atirVar.b);
            atljVar.c(atmy.a);
            atljVar.f((String) atisVar.b);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (r0.a().e() > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        if (r0.a().p(new defpackage.atkh(r7, r9)) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        r8 = defpackage.atkz.a.e();
        r8.X(defpackage.eksq.a, "BugleFileTransfer");
        r8 = (defpackage.ekrd) r8;
        r8.X(defpackage.coie.j, r7);
        ((defpackage.ekrd) r8.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithEncryptionMetadataForFileType", 541, "FileProcessingDatabaseOperationsImpl.kt")).t("Updated file processing table entry with encryption metadata for file type %s.", r9.name());
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
    
        r8 = defpackage.atkz.a.e();
        r8.X(defpackage.eksq.a, "BugleFileTransfer");
        r8 = (defpackage.ekrd) r8;
        r8.X(defpackage.coie.j, r7);
        ((defpackage.ekrd) r8.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithEncryptionMetadataForFileType", 550, "FileProcessingDatabaseOperationsImpl.kt")).t("Failed to update file processing table entry with encryption metadata for file type %s.", r9.name());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(final athh athhVar, cbtf cbtfVar, final atmy atmyVar) {
        if (y()) {
            String[] strArr = atmx.a;
            atmu atmuVar = new atmu();
            atmuVar.ap("updateFileTransferEntryWithEncryptionMetadata");
            if (cbtfVar instanceof cbte) {
                atmuVar.d(((cbte) cbtfVar).a);
            } else {
                if (!(cbtfVar instanceof cbtd)) {
                    throw new fctg();
                }
                atmuVar.f(((cbtd) cbtfVar).a);
            }
            atmuVar.i(new Function() { // from class: atkg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    atmw atmwVar = (atmw) obj;
                    atmwVar.c(athhVar);
                    atmwVar.b(atmyVar);
                    return atmwVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        } else {
            String[] strArr2 = atmx.a;
            atlj atljVar = new atlj();
            atljVar.e(athhVar);
            atljVar.c(atmyVar);
            if (cbtfVar instanceof cbte) {
                atljVar.b(((cbte) cbtfVar).a);
            } else {
                if (!(cbtfVar instanceof cbtd)) {
                    throw new fctg();
                }
                atljVar.d(((cbtd) cbtfVar).a);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0073, code lost:
    
        r8 = defpackage.atkz.a.e();
        r8.X(defpackage.eksq.a, "BugleFileTransfer");
        r8 = (defpackage.ekrd) r8;
        r8.X(defpackage.coie.j, r7);
        ((defpackage.ekrd) r8.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithEncryptionMetadataForFileTypeOld", 505, "FileProcessingDatabaseOperationsImpl.kt")).t("Failed to update file processing table entry with encryption metadata for file type %s.", r9.name());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0096, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
    
        if (r0.a().e() > 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004d, code lost:
    
        if (r0.a().p(new defpackage.atkf(r7, r9)) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        r8 = defpackage.atkz.a.e();
        r8.X(defpackage.eksq.a, "BugleFileTransfer");
        r8 = (defpackage.ekrd) r8;
        r8.X(defpackage.coie.j, r7);
        ((defpackage.ekrd) r8.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithEncryptionMetadataForFileTypeOld", 496, "FileProcessingDatabaseOperationsImpl.kt")).t("Updated file processing table entry with encryption metadata for file type %s.", r9.name());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(final athh athhVar, eyfn eyfnVar, final atmy atmyVar) {
        if (y()) {
            String[] strArr = atmx.a;
            atmu atmuVar = new atmu();
            atmuVar.ap("updateFileTransferEntryWithEncryptionMetadata");
            atmuVar.d(eyfnVar);
            atmuVar.i(new Function() { // from class: atke
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    atmw atmwVar = (atmw) obj;
                    atmwVar.c(athhVar);
                    atmwVar.b(atmyVar);
                    return atmwVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        } else {
            String[] strArr2 = atmx.a;
            atlj atljVar = new atlj();
            atljVar.e(athhVar);
            atljVar.c(atmyVar);
            atljVar.b(eyfnVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0073, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0074, code lost:
    
        r8 = defpackage.atkz.a.j();
        r8.X(defpackage.eksq.a, "BugleFileTransfer");
        r8 = (defpackage.ekrd) r8;
        r8.X(defpackage.coie.j, r7);
        ((defpackage.ekrd) r8.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithHttpRequestResultForFileType", 466, "FileProcessingDatabaseOperationsImpl.kt")).t("Failed to update file transfer entry with HTTP request result for %s.", r9.name());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0098, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
    
        if (r0.a().e() > 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004d, code lost:
    
        if (r0.a().p(new defpackage.atkd(r7, r9)) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004f, code lost:
    
        r8 = defpackage.atkz.a.h();
        r8.X(defpackage.eksq.a, "BugleFileTransfer");
        r8 = (defpackage.ekrd) r8;
        r8.X(defpackage.coie.j, r7);
        ((defpackage.ekrd) r8.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/database/FileProcessingDatabaseOperationsImpl", "updateFileTransferEntryWithHttpRequestResultForFileType", 460, "FileProcessingDatabaseOperationsImpl.kt")).t("Updated file transfer entry with HTTP request result for %s.", r9.name());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x(final athh athhVar, aucj aucjVar, final atmy atmyVar) {
        if (y()) {
            String[] strArr = atmx.a;
            atmu atmuVar = new atmu();
            atmuVar.ap("updateFileTransferEntryWithHttpRequestResult");
            atmuVar.h(aucjVar);
            atmuVar.i(new Function() { // from class: atkc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    atmw atmwVar = (atmw) obj;
                    atmwVar.c(athhVar);
                    atmwVar.b(atmyVar);
                    return atmwVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
        } else {
            String[] strArr2 = atmx.a;
            atlj atljVar = new atlj();
            atljVar.e(athhVar);
            atljVar.c(atmyVar);
            atljVar.g(aucjVar);
        }
    }
}
