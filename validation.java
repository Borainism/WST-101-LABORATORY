if (product.getName() == null || product.getName().length() < 2) {
    return ResponseEntity.badRequest().build();
}
if (product.getPrice() <= 0) {
    return ResponseEntity.badRequest().build();
}