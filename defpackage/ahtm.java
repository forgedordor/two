package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahtm implements ahtn {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations");
    public final fcsu a;
    public final fcsu b;
    private final Context d;
    private final cogw e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final ahzu i;
    private final String j;
    private final feav k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahtm(Context context, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, ahzv ahzvVar) {
        context.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        ahzvVar.getClass();
        this.d = context;
        this.e = cogwVar;
        this.a = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.b = fcsuVar5;
        this.i = ahzvVar.a(c, null, null);
        this.j = "attachment_restore";
        this.k = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void i(File file, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        elec.a(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), new FileOutputStream(file));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ahtn
    public final File a(ParcelFileDescriptor parcelFileDescriptor) throws ahwf {
        parcelFileDescriptor.getClass();
        File file = new File(this.d.getDatabasePath("bugle_backup_db").getParentFile(), "restored_bugle_database_" + this.e.f().toEpochMilli() + ".db");
        try {
            i(file, parcelFileDescriptor);
            return file;
        } catch (FileNotFoundException e) {
            this.i.k("Unable to open file when restoring database");
            throw new ahwf("Unable to open file when restoring database", e);
        } catch (IOException e2) {
            this.i.k("Unable to copy bytes when restoring database");
            throw new ahwf("Unable to open file when restoring database", e2);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Class process forced to load method for inline: aiae.a(aiac):aiad */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x004b */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0 A[Catch: all -> 0x01e9, TryCatch #2 {all -> 0x01e9, blocks: (B:24:0x00b7, B:26:0x00c0, B:31:0x0121, B:34:0x012b, B:36:0x0155, B:38:0x015c, B:40:0x018d, B:42:0x0193, B:44:0x01a6, B:50:0x01ae, B:51:0x01b1, B:37:0x015a, B:52:0x01b2, B:56:0x01bc, B:57:0x01d1, B:59:0x01d3, B:60:0x01e8, B:27:0x00d8, B:29:0x00eb, B:30:0x00ee), top: B:75:0x00b7, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d8 A[Catch: all -> 0x01e9, TryCatch #2 {all -> 0x01e9, blocks: (B:24:0x00b7, B:26:0x00c0, B:31:0x0121, B:34:0x012b, B:36:0x0155, B:38:0x015c, B:40:0x018d, B:42:0x0193, B:44:0x01a6, B:50:0x01ae, B:51:0x01b1, B:37:0x015a, B:52:0x01b2, B:56:0x01bc, B:57:0x01d1, B:59:0x01d3, B:60:0x01e8, B:27:0x00d8, B:29:0x00eb, B:30:0x00ee), top: B:75:0x00b7, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // defpackage.ahtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(UUID uuid, szf szfVar, ParcelFileDescriptor parcelFileDescriptor, fcxy fcxyVar) throws Throwable {
        ahtg ahtgVar;
        Object obj;
        Object obj2;
        ParcelFileDescriptor parcelFileDescriptor2;
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptor3;
        boolean zBooleanValue;
        Object obj3;
        File file;
        UUID uuid2 = uuid;
        szf szfVar2 = szfVar;
        ParcelFileDescriptor parcelFileDescriptor4 = parcelFileDescriptor;
        if (fcxyVar instanceof ahtg) {
            ahtgVar = (ahtg) fcxyVar;
            int i = ahtgVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahtgVar.e = i - Integer.MIN_VALUE;
            } else {
                ahtgVar = new ahtg(this, fcxyVar);
            }
        }
        Object obj4 = ahtgVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = ahtgVar.e;
        if (i2 == 0) {
            fctl.b(obj4);
            try {
                long statSize = parcelFileDescriptor4.getStatSize();
                if (statSize == 0) {
                    ahzu ahzuVar = this.i;
                    ekrz ekrzVar = cqnc.v;
                    ekrzVar.getClass();
                    String strValueOf = String.valueOf(szfVar2.a);
                    ekrz ekrzVar2 = cqnc.b;
                    ekrzVar2.getClass();
                    ahzuVar.r(ekrzVar, strValueOf, ekrzVar2, szfVar2.b, "Could not restore file, file is empty");
                    throw new ahwf();
                }
                ekrw ekrwVarG = c.g();
                ekrwVarG.X(eksq.a, "BugleRestore");
                ekrd ekrdVar = (ekrd) ekrwVarG;
                ekrdVar.X(cqnc.v, String.valueOf(szfVar2.a));
                ekrdVar.X(cqnc.b, szfVar2.b);
                ekrdVar.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "copyAttachmentToRestoreDirectory", 93, "RestoreAttachmentsOperations.kt")).s("attachment size [%d] bytes", statSize);
                ahtt ahttVar = (ahtt) this.g.b();
                ahtgVar.f = uuid2;
                ahtgVar.g = szfVar2;
                ahtgVar.a = parcelFileDescriptor4;
                ahtgVar.b = parcelFileDescriptor4;
                ahtgVar.e = 1;
                Object objA = ahttVar.a(uuid2, ahtgVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj2 = objA;
                parcelFileDescriptor2 = parcelFileDescriptor4;
                zBooleanValue = ((Boolean) obj2).booleanValue();
                if (zBooleanValue) {
                }
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                if (zBooleanValue) {
                }
                i(file, parcelFileDescriptor4);
                fczl.a(parcelFileDescriptor2, null);
                return absolutePath;
            } catch (Throwable th2) {
                th = th2;
                obj = parcelFileDescriptor4;
                th = th;
                parcelFileDescriptor3 = obj;
                throw th;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj = ahtgVar.b;
        Object obj5 = ahtgVar.a;
        szf szfVar3 = ahtgVar.g;
        UUID uuid3 = ahtgVar.f;
        try {
            fctl.b(obj4);
            parcelFileDescriptor4 = obj5;
            uuid2 = uuid3;
            obj2 = obj4;
            parcelFileDescriptor2 = obj;
            szfVar2 = szfVar3;
            try {
                zBooleanValue = ((Boolean) obj2).booleanValue();
                if (zBooleanValue) {
                    File file2 = new File(this.d.getFilesDir(), this.j);
                    if (!file2.exists()) {
                        file2.mkdir();
                    }
                    obj3 = "BugleRestore";
                    String str = String.format("original_part_id_%s_message_%s_restore_timestamp_%s.bin", Long.valueOf(szfVar2.a), szfVar2.b, Long.valueOf(this.e.f().toEpochMilli()));
                    str.getClass();
                    file = new File(file2, str);
                } else {
                    ahwd ahwdVar = (ahwd) this.a.b();
                    ahzy ahzyVarA = szfVar2.a();
                    uuid2.getClass();
                    file = ahwdVar.a(uuid2, ahzyVarA, "bin");
                    obj3 = "BugleRestore";
                }
                String absolutePath2 = file.getAbsolutePath();
                absolutePath2.getClass();
                if (zBooleanValue) {
                    try {
                        aiac aiacVar = (aiac) aiad.a.createBuilder();
                        aiacVar.getClass();
                        aiae.d(absolutePath2, aiacVar);
                        aiae.b(szfVar2.a(), aiacVar);
                        aiad aiadVarA = aiae.a(aiacVar);
                        ahwd ahwdVar2 = (ahwd) this.a.b();
                        uuid2.getClass();
                        ahzy ahzyVar = aiadVarA.c == 3 ? (ahzy) aiadVarA.d : ahzy.a;
                        ahzyVar.getClass();
                        File fileB = ahwdVar2.b(uuid2, ahzyVar);
                        ekrw ekrwVarG2 = ahwd.a.g();
                        ekrwVarG2.X(eksq.a, obj3);
                        ekrd ekrdVar2 = (ekrd) ekrwVarG2;
                        ekrdVar2.V(10, TimeUnit.SECONDS);
                        ekrd ekrdVar3 = (ekrd) ekrdVar2.h("com/google/android/apps/messaging/restore/RestoreWorkflowSettingsService", "writeAttachmentMetadata", 548, "RestoreWorkflowSettingsService.kt");
                        File parentFile = fileB.getParentFile();
                        ekrdVar3.D("Writing metadata file [%s/%s]", parentFile != null ? parentFile.getName() : null, fileB.getName());
                        FileOutputStream fileOutputStream = new FileOutputStream(fileB);
                        try {
                            fileOutputStream.write(aiadVarA.toByteArray());
                            fczl.a(fileOutputStream, null);
                        } finally {
                        }
                    } catch (FileNotFoundException e) {
                        ahzu ahzuVar2 = this.i;
                        ekrz ekrzVar3 = cqnc.v;
                        ekrzVar3.getClass();
                        ahzuVar2.q(ekrzVar3, String.valueOf(szfVar2.a), "Unable to open file when restoring attachment");
                        throw new ahwf("Unable to open file when restoring attachment", e);
                    } catch (IOException e2) {
                        ahzu ahzuVar3 = this.i;
                        ekrz ekrzVar4 = cqnc.v;
                        ekrzVar4.getClass();
                        ahzuVar3.q(ekrzVar4, String.valueOf(szfVar2.a), "Unable to copy bytes when restoring attachment");
                        throw new ahwf("Unable to copy bytes when restoring attachment", e2);
                    }
                }
                i(file, parcelFileDescriptor4);
                fczl.a(parcelFileDescriptor2, null);
                return absolutePath2;
            } catch (Throwable th3) {
                th = th3;
                parcelFileDescriptor3 = parcelFileDescriptor2;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            parcelFileDescriptor3 = obj;
            throw th;
        }
        try {
            throw th;
        } catch (Throwable th5) {
            fczl.a(parcelFileDescriptor3, th);
            throw th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c9, code lost:
    
        if (r8 != r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahth ahthVar;
        boolean z;
        if (fcxyVar instanceof ahth) {
            ahthVar = (ahth) fcxyVar;
            int i = ahthVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahthVar.c = i - Integer.MIN_VALUE;
            } else {
                ahthVar = new ahth(this, fcxyVar);
            }
        }
        Object objA = ahthVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahthVar.c;
        int i3 = 0;
        if (i2 == 0) {
            fctl.b(objA);
            ahtt ahttVar = (ahtt) this.g.b();
            ahthVar.d = uuid;
            ahthVar.c = 1;
            objA = ahttVar.a(uuid, ahthVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uuid = ahthVar.d;
            fctl.b(objA);
            Iterator it = ((List) objA).iterator();
            int i4 = 0;
            while (it.hasNext()) {
                File file = new File(((aiad) it.next()).e);
                if (file.exists()) {
                    if (file.delete()) {
                        i3++;
                    } else {
                        i4++;
                    }
                }
            }
            ahzu ahzuVar = this.i;
            ahzuVar.i("%s restore attachments for session id %s successfully deleted", new Integer(i3), uuid);
            ahzuVar.i("%s restore attachments for session id %s not successfully deleted", new Integer(i4), uuid);
            return fctx.a;
        }
        uuid = ahthVar.d;
        fctl.b(objA);
        if (((Boolean) objA).booleanValue()) {
            File fileC = ((ahwd) this.a.b()).c(uuid);
            File[] fileArrListFiles = fileC.listFiles();
            Integer num = fileArrListFiles != null ? new Integer(fileArrListFiles.length) : null;
            fczq fczqVar = new fczq(new fczs(fileC));
            loop1: while (true) {
                z = true;
                while (fczqVar.hasNext()) {
                    File file2 = (File) fczqVar.next();
                    if (!file2.delete() && file2.exists()) {
                        z = false;
                    } else {
                        if (z) {
                            break;
                        }
                        z = false;
                    }
                }
            }
            if (z) {
                this.i.i("Deleted [%s] attachment files for restore session [%s]", num, uuid);
            } else {
                this.i.l("FAILED to delete attachment files for restore session [%s]", uuid);
            }
            return fctx.a;
        }
        ahwd ahwdVar = (ahwd) this.a.b();
        ahthVar.d = uuid;
        ahthVar.c = 2;
        objA = fdin.a(eicg.a(ahwdVar.b), new ahvg(null, uuid), ahthVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahti ahtiVar;
        String str;
        if (fcxyVar instanceof ahti) {
            ahtiVar = (ahti) fcxyVar;
            int i = ahtiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahtiVar.c = i - Integer.MIN_VALUE;
            } else {
                ahtiVar = new ahti(this, fcxyVar);
            }
        }
        Object objN = ahtiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahtiVar.c;
        if (i2 == 0) {
            fctl.b(objN);
            ahwd ahwdVar = (ahwd) this.a.b();
            ahtiVar.d = uuid;
            ahtiVar.c = 1;
            objN = ahwdVar.n(uuid, ahtiVar);
            if (objN == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uuid = ahtiVar.d;
            fctl.b(objN);
        }
        aiad aiadVar = (aiad) objN;
        File file = null;
        if (aiadVar != null && (str = aiadVar.e) != null) {
            file = new File(str);
        }
        if (file == null) {
            this.i.l("No backup DB found for %s for deletion", uuid);
        } else {
            this.i.i("Backup database deletion for session id %s successful: %s", uuid, Boolean.valueOf(file.delete()));
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r15 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00dd, code lost:
    
        if (c(r2, r0) != r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v0, types: [ahtm] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0163 -> B:29:0x00a4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ahtj ahtjVar;
        ?? r9;
        ?? r8;
        final UUID uuid;
        btqv btqvVar;
        int iIntValue;
        int iIntValue2;
        Iterator it;
        ArrayList arrayList;
        Object obj;
        Object obj2;
        ahto ahtoVar;
        if (fcxyVar instanceof ahtj) {
            ahtjVar = (ahtj) fcxyVar;
            int i = ahtjVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahtjVar.f = i - Integer.MIN_VALUE;
            } else {
                ahtjVar = new ahtj(this, fcxyVar);
            }
        }
        Object objJ = ahtjVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = ahtjVar.f;
        if (i2 == 0) {
            fctl.b(objJ);
            ahwd ahwdVar = (ahwd) this.a.b();
            ahtjVar.f = 1;
            objJ = ahwdVar.j(ahtjVar);
        } else if (i2 == 1) {
            fctl.b(objJ);
        } else {
            if (i2 == 2) {
                uuid = ahtjVar.g;
                ahtoVar = (ahto) ahtjVar.c;
                obj2 = ahtjVar.b;
                obj = ahtjVar.a;
                fctl.b(objJ);
                if (ahtoVar.c != aiaf.COMPLETE_SUCCESS) {
                }
                r8 = obj2;
                r9 = obj;
                fcsu fcsuVar = this.a;
                ahwd ahwdVar2 = (ahwd) fcsuVar.b();
                uuid.getClass();
                ((dqsn) ahwdVar2.c.b()).d("deleteRestoreWorkflowFilesTableDatabaseSync", new Runnable() { // from class: ahtu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final long jA = ahwd.A(uuid);
                        String[] strArr = btsn.a;
                        btsd btsdVar = new btsd();
                        btsdVar.f("deleteDatabaseMetadataSync");
                        btsdVar.a(new Function() { // from class: ahuh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                btsm btsmVar = (btsm) obj3;
                                btsmVar.c(jA);
                                btsmVar.b(btsp.a);
                                return btsmVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        btsdVar.d();
                    }
                });
                ahwd ahwdVar3 = (ahwd) fcsuVar.b();
                uuid.getClass();
                ((dqsn) ahwdVar3.c.b()).d("deleteRestoreWorkflowFilesTableAttachments", new Runnable() { // from class: ahud
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final long jA = ahwd.A(uuid);
                        String[] strArr = btsn.a;
                        btsd btsdVar = new btsd();
                        btsdVar.f("deleteAttachmentMetadataSync");
                        btsdVar.a(new Function() { // from class: ahuf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                btsm btsmVar = (btsm) obj3;
                                btsmVar.c(jA);
                                btsmVar.b(btsp.b);
                                return btsmVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        btsdVar.d();
                    }
                });
                ahtjVar.a = r9;
                ahtjVar.b = r8;
                ahtjVar.c = null;
                ahtjVar.g = null;
                ahtjVar.f = 4;
                String[] strArr = btqy.a;
                btqvVar = new btqv();
                iIntValue = btqy.c().intValue();
                iIntValue2 = btqy.c().intValue();
                if (iIntValue2 < 60760) {
                }
                if (iIntValue >= 60760) {
                }
                if (Boolean.valueOf(btqvVar.a(Optional.of(uuid))) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 == 3) {
                uuid = (UUID) ahtjVar.c;
                r8 = ahtjVar.b;
                r9 = ahtjVar.a;
                fctl.b(objJ);
                fcsu fcsuVar2 = this.a;
                ahwd ahwdVar22 = (ahwd) fcsuVar2.b();
                uuid.getClass();
                ((dqsn) ahwdVar22.c.b()).d("deleteRestoreWorkflowFilesTableDatabaseSync", new Runnable() { // from class: ahtu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final long jA = ahwd.A(uuid);
                        String[] strArr2 = btsn.a;
                        btsd btsdVar = new btsd();
                        btsdVar.f("deleteDatabaseMetadataSync");
                        btsdVar.a(new Function() { // from class: ahuh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                btsm btsmVar = (btsm) obj3;
                                btsmVar.c(jA);
                                btsmVar.b(btsp.a);
                                return btsmVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        btsdVar.d();
                    }
                });
                ahwd ahwdVar32 = (ahwd) fcsuVar2.b();
                uuid.getClass();
                ((dqsn) ahwdVar32.c.b()).d("deleteRestoreWorkflowFilesTableAttachments", new Runnable() { // from class: ahud
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final long jA = ahwd.A(uuid);
                        String[] strArr2 = btsn.a;
                        btsd btsdVar = new btsd();
                        btsdVar.f("deleteAttachmentMetadataSync");
                        btsdVar.a(new Function() { // from class: ahuf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                btsm btsmVar = (btsm) obj3;
                                btsmVar.c(jA);
                                btsmVar.b(btsp.b);
                                return btsmVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        btsdVar.d();
                    }
                });
                ahtjVar.a = r9;
                ahtjVar.b = r8;
                ahtjVar.c = null;
                ahtjVar.g = null;
                ahtjVar.f = 4;
                String[] strArr2 = btqy.a;
                btqvVar = new btqv();
                iIntValue = btqy.c().intValue();
                iIntValue2 = btqy.c().intValue();
                if (iIntValue2 < 60760) {
                }
                if (iIntValue >= 60760) {
                }
                if (Boolean.valueOf(btqvVar.a(Optional.of(uuid))) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r2 = ahtjVar.b;
            ?? r82 = ahtjVar.a;
            fctl.b(objJ);
            it = r2;
            arrayList = r82;
            if (it.hasNext()) {
                ahto ahtoVar2 = (ahto) it.next();
                UUID uuid2 = ahtoVar2.a;
                ahtjVar.a = arrayList;
                ahtjVar.b = it;
                ahtjVar.c = ahtoVar2;
                ahtjVar.g = uuid2;
                ahtjVar.f = 2;
                if (d(uuid2, ahtjVar) != fcylVar) {
                    obj2 = it;
                    uuid = uuid2;
                    obj = arrayList;
                    ahtoVar = ahtoVar2;
                    if (ahtoVar.c != aiaf.COMPLETE_SUCCESS) {
                        ahtjVar.a = obj;
                        ahtjVar.b = obj2;
                        ahtjVar.c = uuid;
                        ahtjVar.g = null;
                        ahtjVar.f = 3;
                    }
                    r8 = obj2;
                    r9 = obj;
                    fcsu fcsuVar22 = this.a;
                    ahwd ahwdVar222 = (ahwd) fcsuVar22.b();
                    uuid.getClass();
                    ((dqsn) ahwdVar222.c.b()).d("deleteRestoreWorkflowFilesTableDatabaseSync", new Runnable() { // from class: ahtu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final long jA = ahwd.A(uuid);
                            String[] strArr22 = btsn.a;
                            btsd btsdVar = new btsd();
                            btsdVar.f("deleteDatabaseMetadataSync");
                            btsdVar.a(new Function() { // from class: ahuh
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    btsm btsmVar = (btsm) obj3;
                                    btsmVar.c(jA);
                                    btsmVar.b(btsp.a);
                                    return btsmVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            btsdVar.d();
                        }
                    });
                    ahwd ahwdVar322 = (ahwd) fcsuVar22.b();
                    uuid.getClass();
                    ((dqsn) ahwdVar322.c.b()).d("deleteRestoreWorkflowFilesTableAttachments", new Runnable() { // from class: ahud
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final long jA = ahwd.A(uuid);
                            String[] strArr22 = btsn.a;
                            btsd btsdVar = new btsd();
                            btsdVar.f("deleteAttachmentMetadataSync");
                            btsdVar.a(new Function() { // from class: ahuf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj3) {
                                    btsm btsmVar = (btsm) obj3;
                                    btsmVar.c(jA);
                                    btsmVar.b(btsp.b);
                                    return btsmVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            btsdVar.d();
                        }
                    });
                    ahtjVar.a = r9;
                    ahtjVar.b = r8;
                    ahtjVar.c = null;
                    ahtjVar.g = null;
                    ahtjVar.f = 4;
                    String[] strArr22 = btqy.a;
                    btqvVar = new btqv();
                    iIntValue = btqy.c().intValue();
                    iIntValue2 = btqy.c().intValue();
                    if (iIntValue2 < 60760) {
                        dqru.x("cleaned_up", iIntValue2);
                    }
                    if (iIntValue >= 60760) {
                        btqvVar.a.put("cleaned_up", (Boolean) true);
                    }
                    if (Boolean.valueOf(btqvVar.a(Optional.of(uuid))) != fcylVar) {
                        it = r8;
                        arrayList = r9;
                        if (it.hasNext()) {
                            return ekfv.a(arrayList);
                        }
                    }
                }
                return fcylVar;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (Iterable) objJ) {
            if (!((ahto) obj3).k) {
                arrayList2.add(obj3);
            }
        }
        this.i.h("Found %s restore executions for deletion", new Integer(arrayList2.size()));
        it = arrayList2.iterator();
        arrayList = arrayList2;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c3, code lost:
    
        if (r2 == r7) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00c3 -> B:28:0x00c5). Please report as a decompilation issue!!! */
    @Override // defpackage.ahtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(UUID uuid, ahtq ahtqVar, fcxy fcxyVar) throws Throwable {
        ahtk ahtkVar;
        final ahtq ahtqVar2;
        ahtq ahtqVar3;
        final UUID uuid2;
        int size;
        ekgb ekgbVar;
        ekqh it;
        ekqh ekqhVar;
        UUID uuid3 = uuid;
        if (fcxyVar instanceof ahtk) {
            ahtkVar = (ahtk) fcxyVar;
            int i = ahtkVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahtkVar.f = i - Integer.MIN_VALUE;
            } else {
                ahtkVar = new ahtk(this, fcxyVar);
            }
        }
        ahtk ahtkVar2 = ahtkVar;
        Object objA = ahtkVar2.d;
        fcyl fcylVar = fcyl.a;
        int i2 = ahtkVar2.f;
        if (i2 == 0) {
            fctl.b(objA);
            ahtt ahttVar = (ahtt) this.g.b();
            ahtkVar2.a = uuid3;
            ahtqVar2 = ahtqVar;
            ahtkVar2.b = ahtqVar2;
            ahtkVar2.f = 1;
            objA = ahttVar.a(uuid3, ahtkVar2);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            ahtq ahtqVar4 = (ahtq) ahtkVar2.b;
            UUID uuid4 = (UUID) ahtkVar2.a;
            fctl.b(objA);
            ahtqVar2 = ahtqVar4;
            uuid3 = uuid4;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    ahtq ahtqVar5 = (ahtq) ahtkVar2.a;
                    fctl.b(objA);
                    ahtqVar3 = ahtqVar5;
                    ekgbVar = (ekgb) objA;
                    it = ekgbVar.iterator();
                    it.getClass();
                    ekqhVar = it;
                    ekgb ekgbVar2 = ekgbVar;
                    ahtq ahtqVar6 = ahtqVar3;
                    while (ekqhVar.hasNext()) {
                    }
                    return new Integer(ekgbVar2.size());
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = ahtkVar2.g;
                ekgbVar = (ekgb) ahtkVar2.b;
                ahtqVar3 = (ahtq) ahtkVar2.a;
                fctl.b(objA);
                ekqhVar = it;
                ekgb ekgbVar22 = ekgbVar;
                ahtq ahtqVar62 = ahtqVar3;
                while (ekqhVar.hasNext()) {
                    E next = ekqhVar.next();
                    next.getClass();
                    btrc btrcVar = (btrc) next;
                    String str = btrcVar.m().e;
                    str.getClass();
                    aiad aiadVarM = btrcVar.m();
                    int i3 = (int) (aiadVarM.c == 3 ? (ahzy) aiadVarM.d : ahzy.a).c;
                    aiad aiadVarM2 = btrcVar.m();
                    h(i3, str, ahtqVar62, (aiadVarM2.c == 3 ? (ahzy) aiadVarM2.d : ahzy.a).e);
                    ahwd ahwdVar = (ahwd) this.a.b();
                    long jK = btrcVar.k();
                    ahtkVar2.a = ahtqVar62;
                    ahtkVar2.b = ekgbVar22;
                    ahtkVar2.g = (ekfx) ekqhVar;
                    ahtkVar2.f = 4;
                    if (ahwdVar.q(jK, ahtkVar2) == fcylVar) {
                        return fcylVar;
                    }
                }
                return new Integer(ekgbVar22.size());
            }
            size = ahtkVar2.c;
            ahtqVar2 = (ahtq) ahtkVar2.b;
            uuid2 = (UUID) ahtkVar2.a;
            fctl.b(objA);
            final ekgb ekgbVar3 = (ekgb) objA;
            size += ekgbVar3.size();
            if (!ekgbVar3.isEmpty()) {
                ekrw ekrwVarH = c.h();
                ekrwVarH.X(eksq.a, "BugleRestore");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "reassociateAttachments", 427, "RestoreAttachmentsOperations.kt")).r("Reassociating a batch of [%s] attachments", ekgbVar3.size());
            }
            ((dqsn) this.b.b()).d("RestoreAttachmentOperations#reassociateAttachments", new Runnable() { // from class: ahtf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    final ekgb ekgbVar4 = ekgbVar3;
                    ekqh it2 = ekgbVar4.iterator();
                    it2.getClass();
                    while (true) {
                        final ahtm ahtmVar = this;
                        if (!it2.hasNext()) {
                            final UUID uuid5 = uuid2;
                            ((dqsn) ahtmVar.b.b()).g(new dqsm() { // from class: ahtb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.dqsm
                                public final eieu a() {
                                    return eiiy.a("RestoreAttachmentOperations::reassociateAttachments::markRestoredMetadata");
                                }
                            }, null, new Runnable() { // from class: ahtc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ekqh it3 = ekgbVar4.iterator();
                                    it3.getClass();
                                    while (it3.hasNext()) {
                                        UUID uuid6 = uuid5;
                                        ahtm ahtmVar2 = ahtmVar;
                                        aiad aiadVar = (aiad) it3.next();
                                        ahwd ahwdVar2 = (ahwd) ahtmVar2.a.b();
                                        aiadVar.getClass();
                                        uuid6.getClass();
                                        ahzy ahzyVar = aiadVar.c == 3 ? (ahzy) aiadVar.d : ahzy.a;
                                        ahzyVar.getClass();
                                        File fileB = ahwdVar2.b(uuid6, ahzyVar);
                                        fileB.renameTo(new File(String.valueOf(fileB.getPath()).concat("_restored")));
                                    }
                                }
                            });
                            return;
                        } else {
                            aiad aiadVar = (aiad) it2.next();
                            String str2 = aiadVar.e;
                            str2.getClass();
                            ahtmVar.h((int) (aiadVar.c == 3 ? (ahzy) aiadVar.d : ahzy.a).c, str2, ahtqVar2, (aiadVar.c == 3 ? (ahzy) aiadVar.d : ahzy.a).e);
                        }
                    }
                }
            });
            if (ekgbVar3.size() <= 0) {
                return new Integer(size);
            }
            ahwd ahwdVar2 = (ahwd) this.a.b();
            int iLongValue = (int) ((Number) this.h.b()).longValue();
            ahtkVar2.a = uuid2;
            ahtkVar2.b = ahtqVar2;
            ahtkVar2.c = size;
            ahtkVar2.f = 2;
            objA = fdin.a(eicg.a(ahwdVar2.b), new ahvy(null, ahwdVar2, uuid2, iLongValue), ahtkVar2);
        }
        if (!((Boolean) objA).booleanValue()) {
            ahwd ahwdVar3 = (ahwd) this.a.b();
            ahtkVar2.a = ahtqVar2;
            ahtkVar2.b = null;
            ahtkVar2.f = 3;
            objA = ahwdVar3.m(uuid3, ahtkVar2);
            if (objA != fcylVar) {
                ahtqVar3 = ahtqVar2;
                ekgbVar = (ekgb) objA;
                it = ekgbVar.iterator();
                it.getClass();
                ekqhVar = it;
                ekgb ekgbVar222 = ekgbVar;
                ahtq ahtqVar622 = ahtqVar3;
                while (ekqhVar.hasNext()) {
                }
                return new Integer(ekgbVar222.size());
            }
            return fcylVar;
        }
        uuid2 = uuid3;
        size = 0;
        ahwd ahwdVar22 = (ahwd) this.a.b();
        int iLongValue2 = (int) ((Number) this.h.b()).longValue();
        ahtkVar2.a = uuid2;
        ahtkVar2.b = ahtqVar2;
        ahtkVar2.c = size;
        ahtkVar2.f = 2;
        objA = fdin.a(eicg.a(ahwdVar22.b), new ahvy(null, ahwdVar22, uuid2, iLongValue2), ahtkVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v24, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v26, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v27, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014c, code lost:
    
        if (r2 != r4) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9 A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:55:0x014e, B:21:0x0051, B:41:0x00d2, B:42:0x00d9, B:45:0x00e9, B:47:0x00ed, B:48:0x0111, B:50:0x0119, B:53:0x0142, B:24:0x005a, B:37:0x00b6, B:34:0x0096, B:38:0x00b9), top: B:62:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:55:0x014e, B:21:0x0051, B:41:0x00d2, B:42:0x00d9, B:45:0x00e9, B:47:0x00ed, B:48:0x0111, B:50:0x0119, B:53:0x0142, B:24:0x005a, B:37:0x00b6, B:34:0x0096, B:38:0x00b9), top: B:62:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:55:0x014e, B:21:0x0051, B:41:0x00d2, B:42:0x00d9, B:45:0x00e9, B:47:0x00ed, B:48:0x0111, B:50:0x0119, B:53:0x0142, B:24:0x005a, B:37:0x00b6, B:34:0x0096, B:38:0x00b9), top: B:62:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142 A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:55:0x014e, B:21:0x0051, B:41:0x00d2, B:42:0x00d9, B:45:0x00e9, B:47:0x00ed, B:48:0x0111, B:50:0x0119, B:53:0x0142, B:24:0x005a, B:37:0x00b6, B:34:0x0096, B:38:0x00b9), top: B:62:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.ahtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(UUID uuid, ahtq ahtqVar, fcxy fcxyVar) throws Throwable {
        ahtl ahtlVar;
        ahtq ahtqVar2;
        UUID uuid2;
        ahtq ahtqVar3;
        ahtq ahtqVar4;
        aiaf aiafVar;
        ahtq ahtqVar5;
        fctx fctxVar;
        UUID uuid3 = uuid;
        if (fcxyVar instanceof ahtl) {
            ahtlVar = (ahtl) fcxyVar;
            int i = ahtlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahtlVar.d = i - Integer.MIN_VALUE;
            } else {
                ahtlVar = new ahtl(this, fcxyVar);
            }
        }
        Object objA = ahtlVar.b;
        Object obj = fcyl.a;
        int i2 = ahtlVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                if (this.k.c()) {
                    ahtt ahttVar = (ahtt) this.g.b();
                    ahtlVar.e = uuid3;
                    ahtqVar2 = ahtqVar;
                    ahtlVar.a = ahtqVar2;
                    ahtlVar.d = 1;
                    objA = ahttVar.a(uuid3, ahtlVar);
                    if (objA != obj) {
                    }
                    return obj;
                }
                return fctx.a;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    Object obj2 = ahtlVar.a;
                    uuid2 = ahtlVar.e;
                    fctl.b(objA);
                    ahtqVar4 = obj2;
                    aiafVar = (aiaf) objA;
                    ahtqVar5 = ahtqVar4;
                    if (!((apve) this.f.b()).a()) {
                        if (aiafVar.compareTo(aiaf.DATABASE_RESTORING) > 0) {
                        }
                    }
                    return fctx.a;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA);
                    int iIntValue = ((Number) objA).intValue();
                    ekrw ekrwVarE = c.e();
                    ekrwVarE.X(eksq.a, "BugleRestore");
                    ekrd ekrdVar = (ekrd) ekrwVarE;
                    ekrdVar.V(10, TimeUnit.SECONDS);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "reassociateAttachmentsBestEffort", 321, "RestoreAttachmentsOperations.kt")).r("Reassociated [%s] attachments", iIntValue);
                    return fctx.a;
                }
                Object obj3 = ahtlVar.a;
                uuid2 = ahtlVar.e;
                fctl.b(objA);
                ahtqVar3 = obj3;
                objA.getClass();
                aiafVar = ((ahto) objA).c;
                ahtqVar5 = ahtqVar3;
                if (!((apve) this.f.b()).a() && aiafVar != aiaf.ATTACHMENTS_RESTORING) {
                    ekrw ekrwVarE2 = c.e();
                    ekrwVarE2.X(eksq.a, "BugleRestore");
                    ekrd ekrdVar2 = (ekrd) ekrwVarE2;
                    ekrdVar2.V(10, TimeUnit.SECONDS);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "reassociateAttachmentsBestEffort", 305, "RestoreAttachmentsOperations.kt")).t("Not reassociating, status = [%s]", aiafVar.name());
                    fctxVar = fctx.a;
                } else if (aiafVar.compareTo(aiaf.DATABASE_RESTORING) > 0) {
                    ekrw ekrwVarE3 = c.e();
                    ekrwVarE3.X(eksq.a, "BugleRestore");
                    ekrd ekrdVar3 = (ekrd) ekrwVarE3;
                    ekrdVar3.V(10, TimeUnit.SECONDS);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "reassociateAttachmentsBestEffort", 313, "RestoreAttachmentsOperations.kt")).t("Not reassociating, status = [%s]", aiafVar.name());
                    fctxVar = fctx.a;
                } else {
                    ahtlVar.e = null;
                    ahtlVar.a = null;
                    ahtlVar.d = 4;
                    objA = f(uuid2, ahtqVar5, ahtlVar);
                }
                return fctxVar;
            }
            Object obj4 = ahtlVar.a;
            UUID uuid4 = ahtlVar.e;
            fctl.b(objA);
            ahtqVar2 = obj4;
            uuid3 = uuid4;
            if (((Boolean) objA).booleanValue()) {
                ahwd ahwdVar = (ahwd) this.a.b();
                ahtlVar.e = uuid3;
                ahtlVar.a = ahtqVar2;
                ahtlVar.d = 2;
                objA = ahwdVar.i.b(uuid3, new ahvq(ahwdVar, uuid3, null), ahtlVar);
                if (objA != obj) {
                    ahtq ahtqVar6 = ahtqVar2;
                    uuid2 = uuid3;
                    ahtqVar4 = ahtqVar6;
                    aiafVar = (aiaf) objA;
                    ahtqVar5 = ahtqVar4;
                    if (!((apve) this.f.b()).a()) {
                    }
                    return fctx.a;
                }
            } else {
                ahwd ahwdVar2 = (ahwd) this.a.b();
                ahtlVar.e = uuid3;
                ahtlVar.a = ahtqVar2;
                ahtlVar.d = 3;
                objA = ahwdVar2.o(uuid3, ahtlVar);
                if (objA != obj) {
                    ahtq ahtqVar7 = ahtqVar2;
                    uuid2 = uuid3;
                    ahtqVar3 = ahtqVar7;
                    objA.getClass();
                    aiafVar = ((ahto) objA).c;
                    ahtqVar5 = ahtqVar3;
                    if (!((apve) this.f.b()).a()) {
                    }
                    return fctx.a;
                }
            }
            return obj;
        } finally {
            this.k.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ahtn
    public final void h(final int i, String str, ahtq ahtqVar, long j) {
        ahtqVar.getClass();
        String[] strArr = bmkn.a;
        bmki bmkiVar = new bmki(bmkn.a);
        bmkiVar.A("updateUriAndLocalCachePathInPartsTable");
        bmkiVar.d(new Function() { // from class: ahtd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String[] strArr2 = bmkn.a;
                bmkm bmkmVar = new bmkm();
                bmkmVar.ap(new dqty("backup_id_map.backup_id", 1, Long.valueOf(i)));
                String[] strArr3 = PartsTable.a;
                bmkmVar.g("parts");
                return bmkmVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        final bmjf bmjfVar = (bmjf) bmkiVar.b().m();
        long jL = bmjfVar.l();
        if (jL == 1) {
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleRestore");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.v, String.valueOf(i));
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "updateUriAndLocalCachePathInPartsTable", 160, "RestoreAttachmentsOperations.kt")).q("Invalid backup id map status STATUS_ID_ASSIGNED");
            throw new IllegalStateException("Invalid backup id map status");
        }
        if (jL == 0) {
            ekrw ekrwVarJ2 = c.j();
            ekrwVarJ2.X(eksq.a, "BugleRestore");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
            ekrdVar2.X(cqnc.v, String.valueOf(i));
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "updateUriAndLocalCachePathInPartsTable", 167, "RestoreAttachmentsOperations.kt")).q("Invalid backup id map status STATUS_ID_INITIALIZED");
            throw new IllegalStateException("Invalid backup id map status");
        }
        if (jL == -1) {
            if (!ahtqVar.a()) {
                ekrw ekrwVarJ3 = c.j();
                ekrwVarJ3.X(eksq.a, "BugleRestore");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ3;
                ekrdVar3.X(cqnc.v, String.valueOf(i));
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "updateUriAndLocalCachePathInPartsTable", 176, "RestoreAttachmentsOperations.kt")).q("Invalid backup id map status STATUS_DUPLICATE");
                return;
            }
            if (bmjfVar.k() == -1) {
                ekrw ekrwVarH = c.h();
                ekrwVarH.X(eksq.a, "BugleRestore");
                ekrd ekrdVar4 = (ekrd) ekrwVarH;
                ekrdVar4.X(cqnc.v, String.valueOf(i));
                ekrdVar4.V(10, TimeUnit.SECONDS);
                ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "updateUriAndLocalCachePathInPartsTable", 188, "RestoreAttachmentsOperations.kt")).q("STATUS_DUPLICATE with no mapped part id, deleting attachment file");
                try {
                    File file = new File(str);
                    if (true != file.exists()) {
                        file = null;
                    }
                    if (file != null) {
                        file.delete();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ekrw ekrwVarJ4 = c.j();
                    ekrwVarJ4.X(eksq.a, "BugleRestore");
                    ekrd ekrdVar5 = (ekrd) ((ekrd) ekrwVarJ4).g(e);
                    ekrdVar5.X(cqnc.v, String.valueOf(i));
                    ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "updateUriAndLocalCachePathInPartsTable", 196, "RestoreAttachmentsOperations.kt")).t("Unable to delete duplicate attachment file [%s]", str);
                    return;
                }
            }
            ekrw ekrwVarH2 = c.h();
            ekrwVarH2.X(eksq.a, "BugleRestore");
            ekrd ekrdVar6 = (ekrd) ekrwVarH2;
            ekrdVar6.X(cqnc.v, String.valueOf(i));
            ekrdVar6.V(10, TimeUnit.SECONDS);
            ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/restore/RestoreAttachmentsOperations", "updateUriAndLocalCachePathInPartsTable", 204, "RestoreAttachmentsOperations.kt")).s("STATUS_DUPLICATE with mapped part id [%s]", bmjfVar.k());
        }
        String[] strArr2 = PartsTable.a;
        bsjh bsjhVar = new bsjh();
        bsjhVar.ap("updateUriAndLocalCachePathInPartsTable");
        bsjhVar.D(new Function() { // from class: ahte
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsjl bsjlVar = (bsjl) obj;
                bsjlVar.getClass();
                bsjlVar.j(String.valueOf(bmjfVar.k()));
                return bsjlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsjhVar.z(Uri.parse("file://".concat(str)));
        bsjhVar.r(str);
        bsjhVar.t(true);
        bsjhVar.n(j);
        if (bsjhVar.b().e() == 0) {
            ahzu ahzuVar = this.i;
            ekrz ekrzVar = cqnc.v;
            ekrzVar.getClass();
            ahzuVar.q(ekrzVar, String.valueOf(i), "Unable to find part id to update");
        }
    }
}
