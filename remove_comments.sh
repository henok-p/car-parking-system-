#!/bin/bash

# Find all Java files and remove comments from them
find /Users/henok/Documents/ParkingManagementSystem-g -name "*.java" -type f | while read -r file; do
    echo "Processing $file..."
    
    # Create a temporary file for processing
    temp_file=$(mktemp)
    
    # Remove all comments using sed
    # First remove single-line comments
    # Then remove multi-line comments
    # The -E flag enables extended regex patterns
    # The -i '' does in-place editing
    sed -E '/^\s*\/\//d; /^\s*\/\*/,/\*\//d' "$file" > "$temp_file"
    
    # Move the temporary file back to the original file
    mv "$temp_file" "$file"
    
    echo "Processed $file"
done

echo "All Java files have been processed. Comments have been removed."
