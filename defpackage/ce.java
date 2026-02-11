package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ce implements Closeable {
    private final File a;
    private final long b;
    private final File c;
    private final RandomAccessFile d;
    private final FileChannel e;
    private final FileLock f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ce(File file, File file2) throws Throwable {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.a = file;
        this.c = file2;
        this.b = c(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e) {
                e = e;
                f(this.e);
                throw e;
            } catch (Error e2) {
                e = e2;
                f(this.e);
                throw e;
            } catch (RuntimeException e3) {
                e = e3;
                f(this.e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e4) {
            f(this.d);
            throw e4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long b(File file) {
        long jLastModified = file.lastModified();
        if (jLastModified == -1) {
            return -2L;
        }
        return jLastModified;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long c(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length();
            long j = (-22) + length;
            if (j < 0) {
                throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
            }
            long j2 = length - 65558;
            if (j2 < 0) {
                j2 = 0;
            }
            int iReverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == iReverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    long jReverseBytes = Integer.reverseBytes(randomAccessFile.readInt());
                    CRC32 crc32 = new CRC32();
                    randomAccessFile.seek(Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L);
                    long j3 = jReverseBytes & 4294967295L;
                    byte[] bArr = new byte[16384];
                    int i = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j3));
                    while (i != -1) {
                        crc32.update(bArr, 0, i);
                        j3 -= i;
                        if (j3 == 0) {
                            break;
                        }
                        i = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j3));
                    }
                    long value = crc32.getValue();
                    randomAccessFile.close();
                    if (value == -1) {
                        return -2L;
                    }
                    return value;
                }
                j--;
            } while (j >= j2);
            throw new ZipException("End Of Central Directory signature not found");
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static SharedPreferences d(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x027c, code lost:
    
        r12 = r12 + 1;
        r13 = r11.getEntry(defpackage.a.e(r12, "classes", ".dex"));
        r6 = r16;
        r2 = r17;
        r7 = r18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List e() throws IOException {
        String str;
        String str2;
        ArrayList arrayList;
        String str3 = ".zip";
        File file = this.a;
        String strValueOf = String.valueOf(file.getName());
        cc ccVar = new cc();
        File file2 = this.c;
        File[] fileArrListFiles = file2.listFiles(ccVar);
        String strConcat = strValueOf.concat(".classes");
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + file2.getPath() + ").");
        } else {
            for (File file3 : fileArrListFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file3.getPath() + " of size " + file3.length());
                if (file3.delete()) {
                    Log.i("MultiDex", "Deleted old file ".concat(String.valueOf(file3.getPath())));
                } else {
                    Log.w("MultiDex", "Failed to delete old file ".concat(String.valueOf(file3.getPath())));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipEntry entry = zipFile.getEntry(a.e(2, "classes", ".dex"));
            int i = 2;
            while (entry != null) {
                cd cdVar = new cd(file2, strConcat + i + str3);
                arrayList2.add(cdVar);
                Log.i("MultiDex", "Extraction is needed for file " + cdVar);
                int i2 = 0;
                boolean z = false;
                while (true) {
                    if (i2 >= 3) {
                        str = str3;
                        str2 = strConcat;
                        arrayList = arrayList2;
                        if (!z) {
                            throw new IOException("Could not create zip file " + cdVar.getAbsolutePath() + " for secondary dex (" + i + ")");
                        }
                    } else {
                        if (z) {
                            str = str3;
                            str2 = strConcat;
                            arrayList = arrayList2;
                            break;
                        }
                        int i3 = i2 + 1;
                        InputStream inputStream = zipFile.getInputStream(entry);
                        File fileCreateTempFile = File.createTempFile("tmp-".concat(strConcat), str3, cdVar.getParentFile());
                        String str4 = str3;
                        Log.i("MultiDex", "Extracting ".concat(String.valueOf(fileCreateTempFile.getPath())));
                        try {
                            String str5 = strConcat;
                            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
                            try {
                                ZipEntry zipEntry = new ZipEntry("classes.dex");
                                ArrayList arrayList3 = arrayList2;
                                zipEntry.setTime(entry.getTime());
                                zipOutputStream.putNextEntry(zipEntry);
                                byte[] bArr = new byte[16384];
                                for (int i4 = inputStream.read(bArr); i4 != -1; i4 = inputStream.read(bArr)) {
                                    zipOutputStream.write(bArr, 0, i4);
                                }
                                zipOutputStream.closeEntry();
                                zipOutputStream.close();
                                if (!fileCreateTempFile.setReadOnly()) {
                                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + cdVar.getAbsolutePath() + "\")");
                                }
                                Log.i("MultiDex", "Renaming to " + cdVar.getPath());
                                if (!fileCreateTempFile.renameTo(cdVar)) {
                                    throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + cdVar.getAbsolutePath() + "\"");
                                }
                                try {
                                    cdVar.a = c(cdVar);
                                    z = true;
                                } catch (IOException e) {
                                    Log.w("MultiDex", "Failed to read crc from " + cdVar.getAbsolutePath(), e);
                                    z = false;
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append("Extraction ");
                                sb.append(z ? "succeeded" : "failed");
                                sb.append(" '");
                                sb.append(cdVar.getAbsolutePath());
                                sb.append("': length ");
                                sb.append(cdVar.length());
                                sb.append(" - crc: ");
                                sb.append(cdVar.a);
                                Log.i("MultiDex", sb.toString());
                                if (!z) {
                                    cdVar.delete();
                                    if (cdVar.exists()) {
                                        Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + cdVar.getPath() + "'");
                                    }
                                }
                                i2 = i3;
                                strConcat = str5;
                                str3 = str4;
                                arrayList2 = arrayList3;
                            } catch (Throwable th) {
                                zipOutputStream.close();
                                throw th;
                            }
                        } finally {
                            f(inputStream);
                            fileCreateTempFile.delete();
                        }
                    }
                }
            }
            ArrayList arrayList4 = arrayList2;
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w("MultiDex", "Failed to close resource", e2);
            }
            return arrayList4;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("MultiDex", "Failed to close resource", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void g(Context context, long j, long j2, List list) {
        SharedPreferences.Editor editorEdit = d(context).edit();
        editorEdit.putLong("timestamp", j);
        editorEdit.putLong("crc", j2);
        editorEdit.putInt("dex.number", list.size() + 1);
        Iterator it = list.iterator();
        int i = 2;
        while (it.hasNext()) {
            cd cdVar = (cd) it.next();
            editorEdit.putLong(a.g(i, "dex.crc."), cdVar.a);
            editorEdit.putLong(a.g(i, "dex.time."), cdVar.lastModified());
            i++;
        }
        editorEdit.commit();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List a(Context context, boolean z) throws IOException {
        List arrayList;
        StringBuilder sb = new StringBuilder("MultiDexExtractor.load(");
        File file = this.a;
        sb.append(file.getPath());
        sb.append(", ");
        sb.append(z);
        sb.append(", )");
        Log.i("MultiDex", sb.toString());
        if (!this.f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (z) {
            Log.i("MultiDex", "Forced extraction must be performed.");
        } else {
            long j = this.b;
            SharedPreferences sharedPreferencesD = d(context);
            long j2 = -1;
            if (sharedPreferencesD.getLong("timestamp", -1L) == b(file) && sharedPreferencesD.getLong("crc", -1L) == j) {
                try {
                    Log.i("MultiDex", "loading existing secondary dex files");
                    String strConcat = String.valueOf(file.getName()).concat(".classes");
                    SharedPreferences sharedPreferencesD2 = d(context);
                    int i = sharedPreferencesD2.getInt("dex.number", 1);
                    arrayList = new ArrayList(i - 1);
                    int i2 = 2;
                    while (i2 <= i) {
                        cd cdVar = new cd(this.c, strConcat + i2 + ".zip");
                        if (!cdVar.isFile()) {
                            throw new IOException("Missing extracted secondary dex file '" + cdVar.getPath() + "'");
                        }
                        cdVar.a = c(cdVar);
                        long j3 = sharedPreferencesD2.getLong(a.f(i2, "", "dex.crc."), j2);
                        long j4 = sharedPreferencesD2.getLong(a.f(i2, "", "dex.time."), j2);
                        long jLastModified = cdVar.lastModified();
                        if (j4 == jLastModified) {
                            int i3 = i;
                            SharedPreferences sharedPreferences = sharedPreferencesD2;
                            if (j3 == cdVar.a) {
                                arrayList.add(cdVar);
                                i2++;
                                sharedPreferencesD2 = sharedPreferences;
                                i = i3;
                                j2 = -1;
                            }
                        }
                        throw new IOException("Invalid extracted dex: " + cdVar + " (key \"\"), expected modification time: " + j4 + ", modification time: " + jLastModified + ", expected crc: " + j3 + ", file crc: " + cdVar.a);
                    }
                } catch (IOException e) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
                    List listE = e();
                    g(context, b(this.a), this.b, listE);
                    arrayList = listE;
                }
                Log.i("MultiDex", "load found " + arrayList.size() + " secondary dex files");
                return arrayList;
            }
            Log.i("MultiDex", "Detected that extraction must be performed.");
        }
        List listE2 = e();
        g(context, b(file), this.b, listE2);
        arrayList = listE2;
        Log.i("MultiDex", "load found " + arrayList.size() + " secondary dex files");
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.release();
        this.e.close();
        this.d.close();
    }
}
