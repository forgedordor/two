package defpackage;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.android.vcard.VCardConfig;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.internal.IWearableService;
import com.google.android.gms.wearable.internal.PutDataResponse;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.FutureTask;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class deqo extends dept {
    final /* synthetic */ PutDataRequest a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public deqo(dcfq dcfqVar, PutDataRequest putDataRequest) {
        super(dcfqVar);
        this.a = putDataRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ dcfx a(Status status) {
        return new deqt(status, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f5  */
    @Override // defpackage.dcgp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* bridge */ /* synthetic */ void b(dcev dcevVar) throws Throwable {
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        char c;
        PutDataRequest putDataRequest = this.a;
        dety detyVar = (dety) dcevVar;
        Iterator it = putDataRequest.c().entrySet().iterator();
        while (it.hasNext()) {
            Asset asset = (Asset) ((Map.Entry) it.next()).getValue();
            if (asset.a == null && asset.b == null && asset.c == null && asset.d == null) {
                throw new IllegalArgumentException("Put for " + String.valueOf(putDataRequest.a) + " contains invalid asset: " + String.valueOf(asset));
            }
        }
        PutDataRequest putDataRequestB = PutDataRequest.b(putDataRequest.a);
        putDataRequestB.c = putDataRequest.c;
        if (putDataRequest.d == 0) {
            putDataRequestB.e();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : putDataRequest.c().entrySet()) {
            Asset asset2 = (Asset) entry.getValue();
            byte[] bArr = asset2.a;
            if (bArr != null) {
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                    if (Log.isLoggable("WearableClient", 3)) {
                        c = 1;
                        Log.d("WearableClient", "processAssets: replacing data with FD in asset: " + String.valueOf(asset2) + " read:" + String.valueOf(parcelFileDescriptorArrCreatePipe[0]) + " write:" + String.valueOf(parcelFileDescriptorArrCreatePipe[1]));
                    } else {
                        c = 1;
                    }
                    putDataRequestB.d((String) entry.getKey(), Asset.a(parcelFileDescriptorArrCreatePipe[0]));
                    FutureTask futureTask = new FutureTask(new detx(parcelFileDescriptorArrCreatePipe[c], bArr));
                    arrayList.add(futureTask);
                    detyVar.a.submit(futureTask);
                } catch (IOException e) {
                    throw new IllegalStateException("Unable to create ParcelFileDescriptor for asset in request: ".concat(putDataRequest.toString()), e);
                }
            } else {
                Uri uri = asset2.d;
                File file = null;
                if (uri != null) {
                    try {
                        putDataRequestB.d((String) entry.getKey(), Asset.a(detyVar.c.getContentResolver().openFileDescriptor(uri, "r")));
                    } catch (FileNotFoundException unused) {
                        new detu(this, arrayList).onPutData(new PutDataResponse(4005, null));
                        Log.w("WearableClient", "Couldn't resolve asset URI: ".concat(String.valueOf(String.valueOf(asset2.d))));
                        return;
                    }
                } else {
                    ParcelFileDescriptor parcelFileDescriptor = asset2.c;
                    if (parcelFileDescriptor != null) {
                        try {
                            File file2 = (File) detyVar.v.get();
                            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                            try {
                                file2.mkdirs();
                                fileCreateTempFile = File.createTempFile("asset", ".tmp", file2);
                                try {
                                    fileOutputStream = new FileOutputStream(fileCreateTempFile);
                                    try {
                                        try {
                                            byte[] bArr2 = new byte[10240];
                                            while (true) {
                                                int i = autoCloseInputStream.read(bArr2);
                                                if (i < 0) {
                                                    break;
                                                } else {
                                                    fileOutputStream.write(bArr2, 0, i);
                                                }
                                            }
                                            deup.a(autoCloseInputStream);
                                            deup.a(fileOutputStream);
                                            deup.a(autoCloseInputStream);
                                            try {
                                                try {
                                                    putDataRequestB.d((String) entry.getKey(), Asset.a(ParcelFileDescriptor.open(fileCreateTempFile, VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES)));
                                                    if (fileCreateTempFile != null) {
                                                        fileCreateTempFile.delete();
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    file = fileCreateTempFile;
                                                    if (file != null) {
                                                        file.delete();
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e2) {
                                                e = e2;
                                                Log.w("WearableClient", "DataItem asset copy failed", e);
                                                new detu(this, arrayList).onPutData(new PutDataResponse(4005, null));
                                                Log.w("WearableClient", a.E(asset2.c, "Couldn't asset from a file descriptor: "));
                                                if (fileCreateTempFile != null) {
                                                    fileCreateTempFile.delete();
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            deup.a(autoCloseInputStream);
                                            deup.a(fileOutputStream);
                                            fileCreateTempFile.delete();
                                            throw th;
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        throw new RuntimeException(e);
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    fileOutputStream = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = null;
                                    deup.a(autoCloseInputStream);
                                    deup.a(fileOutputStream);
                                    fileCreateTempFile.delete();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                deup.a(autoCloseInputStream);
                                throw th4;
                            }
                        } catch (IOException e5) {
                            e = e5;
                            fileCreateTempFile = null;
                        } catch (Throwable th5) {
                            th = th5;
                            if (file != null) {
                            }
                            throw th;
                        }
                    } else {
                        putDataRequestB.d((String) entry.getKey(), asset2);
                    }
                }
            }
        }
        ((IWearableService) detyVar.w()).putData(new detu(this, arrayList), putDataRequestB);
    }
}
