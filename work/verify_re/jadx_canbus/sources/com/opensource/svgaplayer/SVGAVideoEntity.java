package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import com.opensource.svgaplayer.entities.SVGAAudioEntity;
import com.opensource.svgaplayer.entities.SVGAVideoSpriteEntity;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.proto.MovieParams;
import com.opensource.svgaplayer.proto.SpriteEntity;
import com.opensource.svgaplayer.utils.SVGARect;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SVGAVideoEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\b\u0010=\u001a\u00020>H\u0004J\u001b\u0010?\u001a\u00020>2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0AH\u0000¢\u0006\u0002\bBJ\u001e\u0010C\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u00072\f\u0010D\u001a\b\u0012\u0004\u0012\u00020>0AH\u0002J\u0010\u0010E\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0007H\u0002J\u0010\u0010E\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0007H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u000fR&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00103\u001a\b\u0012\u0004\u0012\u0002040\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR$\u00108\u001a\u0002072\u0006\u0010\t\u001a\u000207@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006G"}, d2 = {"Lcom/opensource/svgaplayer/SVGAVideoEntity;", "", "obj", "Lorg/json/JSONObject;", "cacheDir", "Ljava/io/File;", "(Lorg/json/JSONObject;Ljava/io/File;)V", "Lcom/opensource/svgaplayer/proto/MovieEntity;", "(Lcom/opensource/svgaplayer/proto/MovieEntity;Ljava/io/File;)V", "<set-?>", "", "FPS", "getFPS", "()I", "setFPS", "(I)V", "antiAlias", "", "getAntiAlias", "()Z", "setAntiAlias", "(Z)V", "audios", "", "Lcom/opensource/svgaplayer/entities/SVGAAudioEntity;", "getAudios$library_release", "()Ljava/util/List;", "setAudios$library_release", "(Ljava/util/List;)V", "frames", "getFrames", "setFrames", "images", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "getImages$library_release", "()Ljava/util/HashMap;", "setImages$library_release", "(Ljava/util/HashMap;)V", "movieItem", "getMovieItem", "()Lcom/opensource/svgaplayer/proto/MovieEntity;", "setMovieItem", "(Lcom/opensource/svgaplayer/proto/MovieEntity;)V", "soundPool", "Landroid/media/SoundPool;", "getSoundPool$library_release", "()Landroid/media/SoundPool;", "setSoundPool$library_release", "(Landroid/media/SoundPool;)V", "sprites", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteEntity;", "getSprites$library_release", "setSprites$library_release", "Lcom/opensource/svgaplayer/utils/SVGARect;", "videoSize", "getVideoSize", "()Lcom/opensource/svgaplayer/utils/SVGARect;", "setVideoSize", "(Lcom/opensource/svgaplayer/utils/SVGARect;)V", "finalize", "", "prepare", "callback", "Lkotlin/Function0;", "prepare$library_release", "resetAudios", "completionBlock", "resetImages", "resetSprites", "library_release"}, k = 1, mv = {1, 1, 13})
public final class SVGAVideoEntity {
    private int FPS;
    private boolean antiAlias;
    private List<SVGAAudioEntity> audios;
    private File cacheDir;
    private int frames;
    private HashMap<String, Bitmap> images;
    private MovieEntity movieItem;
    private SoundPool soundPool;
    private List<SVGAVideoSpriteEntity> sprites;
    private SVGARect videoSize;

    protected final void finalize() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
        }
        this.soundPool = (SoundPool) null;
        this.images.clear();
    }

    public final boolean getAntiAlias() {
        return this.antiAlias;
    }

    public final void setAntiAlias(boolean z) {
        this.antiAlias = z;
    }

    private final void setVideoSize(SVGARect sVGARect) {
        this.videoSize = sVGARect;
    }

    public final SVGARect getVideoSize() {
        return this.videoSize;
    }

    private final void setFPS(int i) {
        this.FPS = i;
    }

    public final int getFPS() {
        return this.FPS;
    }

    private final void setFrames(int i) {
        this.frames = i;
    }

    public final int getFrames() {
        return this.frames;
    }

    public final List<SVGAVideoSpriteEntity> getSprites$library_release() {
        return this.sprites;
    }

    public final void setSprites$library_release(List<SVGAVideoSpriteEntity> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.sprites = list;
    }

    public final List<SVGAAudioEntity> getAudios$library_release() {
        return this.audios;
    }

    public final void setAudios$library_release(List<SVGAAudioEntity> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.audios = list;
    }

    /* JADX INFO: renamed from: getSoundPool$library_release, reason: from getter */
    public final SoundPool getSoundPool() {
        return this.soundPool;
    }

    public final void setSoundPool$library_release(SoundPool soundPool) {
        this.soundPool = soundPool;
    }

    public final HashMap<String, Bitmap> getImages$library_release() {
        return this.images;
    }

    public final void setImages$library_release(HashMap<String, Bitmap> map) {
        Intrinsics.checkParameterIsNotNull(map, "<set-?>");
        this.images = map;
    }

    public SVGAVideoEntity(JSONObject obj, File cacheDir) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
        this.antiAlias = true;
        this.videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.FPS = 15;
        this.sprites = CollectionsKt.emptyList();
        this.audios = CollectionsKt.emptyList();
        this.images = new HashMap<>();
        this.cacheDir = cacheDir;
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("movie");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("viewBox");
            if (jSONObjectOptJSONObject2 != null) {
                this.videoSize = new SVGARect(0.0d, 0.0d, jSONObjectOptJSONObject2.optDouble("width", 0.0d), jSONObjectOptJSONObject2.optDouble("height", 0.0d));
            }
            this.FPS = jSONObjectOptJSONObject.optInt("fps", 20);
            this.frames = jSONObjectOptJSONObject.optInt("frames", 0);
        }
        try {
            resetImages(obj);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        resetSprites(obj);
    }

    public final MovieEntity getMovieItem() {
        return this.movieItem;
    }

    public final void setMovieItem(MovieEntity movieEntity) {
        this.movieItem = movieEntity;
    }

    public SVGAVideoEntity(MovieEntity obj, File cacheDir) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
        this.antiAlias = true;
        this.videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.FPS = 15;
        this.sprites = CollectionsKt.emptyList();
        this.audios = CollectionsKt.emptyList();
        this.images = new HashMap<>();
        this.movieItem = obj;
        this.cacheDir = cacheDir;
        MovieParams movieParams = obj.params;
        if (movieParams != null) {
            Float f = movieParams.viewBoxWidth;
            double dFloatValue = f != null ? f.floatValue() : 0.0f;
            Float f2 = movieParams.viewBoxHeight;
            this.videoSize = new SVGARect(0.0d, 0.0d, dFloatValue, f2 != null ? f2.floatValue() : 0.0f);
            Integer num = movieParams.fps;
            this.FPS = num != null ? num.intValue() : 20;
            Integer num2 = movieParams.frames;
            this.frames = num2 != null ? num2.intValue() : 0;
        }
        try {
            resetImages(obj);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        resetSprites(obj);
    }

    public final void prepare$library_release(final Function0<Unit> callback) throws IOException {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        MovieEntity movieEntity = this.movieItem;
        if (movieEntity != null) {
            resetAudios(movieEntity, new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAVideoEntity$prepare$$inlined$let$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    callback.invoke();
                }
            });
        } else {
            callback.invoke();
        }
    }

    private final void resetImages(JSONObject obj) {
        Bitmap bitmapDecodeFile;
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("images");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "imgObjects.keys()");
            while (itKeys.hasNext()) {
                String imageKey = itKeys.next();
                SVGAVideoEntityKt.options.inPreferredConfig = Bitmap.Config.RGB_565;
                String str = this.cacheDir.getAbsolutePath() + "/" + jSONObjectOptJSONObject.get(imageKey);
                Bitmap bitmapDecodeFile2 = new File(str).exists() ? BitmapFactory.decodeFile(str, SVGAVideoEntityKt.options) : null;
                Intrinsics.checkExpressionValueIsNotNull(imageKey, "imageKey");
                String strReplace$default = StringsKt.replace$default(imageKey, ".matte", "", false, 4, (Object) null);
                if (bitmapDecodeFile2 != null) {
                    this.images.put(strReplace$default, bitmapDecodeFile2);
                } else {
                    String str2 = this.cacheDir.getAbsolutePath() + "/" + jSONObjectOptJSONObject.get(imageKey) + ".png";
                    Bitmap bitmapDecodeFile3 = new File(str2).exists() ? BitmapFactory.decodeFile(str2, SVGAVideoEntityKt.options) : null;
                    if (bitmapDecodeFile3 != null) {
                        this.images.put(strReplace$default, bitmapDecodeFile3);
                    } else {
                        String str3 = this.cacheDir.getAbsolutePath() + "/" + imageKey + ".png";
                        String str4 = new File(str3).exists() ? str3 : null;
                        if (str4 != null && (bitmapDecodeFile = BitmapFactory.decodeFile(str4, SVGAVideoEntityKt.options)) != null) {
                            this.images.put(strReplace$default, bitmapDecodeFile);
                        }
                    }
                }
            }
        }
    }

    private final void resetImages(MovieEntity obj) {
        Set<Map.Entry<String, ByteString>> setEntrySet;
        Bitmap bitmapDecodeFile;
        Map<String, ByteString> map = obj.images;
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return;
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String imageKey = (String) entry.getKey();
            SVGAVideoEntityKt.options.inPreferredConfig = Bitmap.Config.RGB_565;
            byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
            Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArray");
            if (byteArray.length >= 4) {
                List<Byte> listSlice = ArraysKt.slice(byteArray, new IntRange(0, 3));
                if (listSlice.get(0).byteValue() != 73 || listSlice.get(1).byteValue() != 68 || listSlice.get(2).byteValue() != 51) {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, SVGAVideoEntityKt.options);
                    if (bitmapDecodeByteArray != null) {
                        HashMap<String, Bitmap> map2 = this.images;
                        Intrinsics.checkExpressionValueIsNotNull(imageKey, "imageKey");
                        map2.put(imageKey, bitmapDecodeByteArray);
                    } else {
                        String strUtf8 = ((ByteString) entry.getValue()).utf8();
                        if (strUtf8 != null) {
                            String str = this.cacheDir.getAbsolutePath() + "/" + strUtf8;
                            Bitmap bitmapDecodeFile2 = new File(str).exists() ? BitmapFactory.decodeFile(str, SVGAVideoEntityKt.options) : null;
                            if (bitmapDecodeFile2 != null) {
                                this.images.put(imageKey, bitmapDecodeFile2);
                            } else {
                                String str2 = this.cacheDir.getAbsolutePath() + "/" + imageKey + ".png";
                                String str3 = new File(str2).exists() ? str2 : null;
                                if (str3 != null && (bitmapDecodeFile = BitmapFactory.decodeFile(str3, SVGAVideoEntityKt.options)) != null) {
                                    this.images.put(imageKey, bitmapDecodeFile);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void resetSprites(JSONObject obj) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = obj.optJSONArray("sprites");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new SVGAVideoSpriteEntity(jSONObjectOptJSONObject));
                }
            }
        }
        this.sprites = CollectionsKt.toList(arrayList);
    }

    private final void resetSprites(MovieEntity obj) {
        ArrayList arrayListEmptyList;
        List<SpriteEntity> list = obj.sprites;
        if (list == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<SpriteEntity> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (SpriteEntity it : list2) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                arrayList.add(new SVGAVideoSpriteEntity(it));
            }
            arrayListEmptyList = arrayList;
        }
        this.sprites = arrayListEmptyList;
    }

    private final void resetAudios(final MovieEntity obj, final Function0<Unit> completionBlock) throws IOException {
        SoundPool soundPool;
        Set<Map.Entry<String, ByteString>> setEntrySet;
        List<AudioEntity> list = obj.audios;
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            final List<AudioEntity> list2 = list;
            if (list2 != null) {
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 0;
                if (Build.VERSION.SDK_INT >= 21) {
                    soundPool = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build()).setMaxStreams(Math.min(12, list2.size())).build();
                } else {
                    soundPool = new SoundPool(Math.min(12, list2.size()), 3, 0);
                }
                HashMap map = new HashMap();
                soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.opensource.svgaplayer.SVGAVideoEntity$resetAudios$$inlined$let$lambda$1
                    @Override // android.media.SoundPool.OnLoadCompleteListener
                    public final void onLoadComplete(SoundPool soundPool2, int i, int i2) {
                        intRef.element++;
                        if (intRef.element >= list2.size()) {
                            completionBlock.invoke();
                        }
                    }
                });
                HashMap map2 = new HashMap();
                Map<String, ByteString> map3 = obj.images;
                if (map3 != null && (setEntrySet = map3.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String imageKey = (String) entry.getKey();
                        byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                        Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArray");
                        if (byteArray.length >= 4) {
                            List<Byte> listSlice = ArraysKt.slice(byteArray, new IntRange(0, 3));
                            if (listSlice.get(0).byteValue() == 73 && listSlice.get(1).byteValue() == 68 && listSlice.get(2).byteValue() == 51) {
                                Intrinsics.checkExpressionValueIsNotNull(imageKey, "imageKey");
                                map2.put(imageKey, byteArray);
                            }
                        }
                    }
                }
                HashMap map4 = map2;
                if (map4.size() > 0) {
                    for (Map.Entry entry2 : map4.entrySet()) {
                        File tmpFile = File.createTempFile((String) entry2.getKey(), ".mp3");
                        FileOutputStream fileOutputStream = new FileOutputStream(tmpFile);
                        fileOutputStream.write((byte[]) entry2.getValue());
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        Object key = entry2.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(tmpFile, "tmpFile");
                        map.put(key, tmpFile);
                    }
                }
                List<AudioEntity> list3 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (AudioEntity audio : list3) {
                    Intrinsics.checkExpressionValueIsNotNull(audio, "audio");
                    SVGAAudioEntity sVGAAudioEntity = new SVGAAudioEntity(audio);
                    File file = (File) map.get(audio.audioKey);
                    if (file != null) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        FileDescriptor fd = fileInputStream.getFD();
                        Integer num = audio.startTime;
                        double dIntValue = num != null ? num.intValue() : 0;
                        Integer num2 = audio.totalTime;
                        sVGAAudioEntity.setSoundID(Integer.valueOf(soundPool.load(fd, (long) ((dIntValue / ((double) (num2 != null ? num2.intValue() : 0))) * ((double) fileInputStream.available())), fileInputStream.available(), 1)));
                        fileInputStream.close();
                    }
                    arrayList.add(sVGAAudioEntity);
                    soundPool = soundPool;
                    map = map;
                }
                this.audios = arrayList;
                this.soundPool = soundPool;
                return;
            }
        }
        completionBlock.invoke();
    }
}
