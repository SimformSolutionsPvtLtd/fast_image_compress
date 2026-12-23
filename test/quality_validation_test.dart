import 'dart:typed_data';

import 'package:fast_image_compress/fast_image_compress.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  // Cancelled / empty input returns right after validation, so no platform
  // channel is needed.
  Future<Uint8List?>? compressOne(int quality) {
    final compressor = FastImageCompress()..isCompressionCancelled = true;
    return compressor.compressImage(imageData: Uint8List(0), quality: quality);
  }

  Future<List<Uint8List>> compressList(int quality) =>
      FastImageCompress().compressImageList(images: [], quality: quality);

  for (final quality in [-1, 101]) {
    test('compressImage rejects quality $quality', () {
      expect(() => compressOne(quality), throwsAssertionError);
    });

    test('compressImageList rejects quality $quality', () async {
      await expectLater(compressList(quality), throwsAssertionError);
    });
  }

  for (final quality in [0, 100]) {
    test('compressImage accepts quality $quality', () {
      expect(compressOne(quality), isNull);
    });

    test('compressImageList accepts quality $quality', () async {
      expect(await compressList(quality), isEmpty);
    });
  }
}
